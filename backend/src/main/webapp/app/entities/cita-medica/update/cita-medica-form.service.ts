import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { ICitaMedica, NewCitaMedica } from '../cita-medica.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICitaMedica for edit and NewCitaMedicaFormGroupInput for create.
 */
type CitaMedicaFormGroupInput = ICitaMedica | PartialWithRequiredKeyOf<NewCitaMedica>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICitaMedica | NewCitaMedica> = Omit<
  T,
  'fechaHoraCita' | 'fechaHoraLlegada' | 'fechaCreacion' | 'fechaActualizacion'
> & {
  fechaHoraCita?: string | null;
  fechaHoraLlegada?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type CitaMedicaFormRawValue = FormValueOf<ICitaMedica>;

type NewCitaMedicaFormRawValue = FormValueOf<NewCitaMedica>;

type CitaMedicaFormDefaults = Pick<NewCitaMedica, 'id' | 'fechaHoraCita' | 'fechaHoraLlegada' | 'fechaCreacion' | 'fechaActualizacion'>;

type CitaMedicaFormGroupContent = {
  id: FormControl<CitaMedicaFormRawValue['id'] | NewCitaMedica['id']>;
  codigoCita: FormControl<CitaMedicaFormRawValue['codigoCita']>;
  fechaHoraCita: FormControl<CitaMedicaFormRawValue['fechaHoraCita']>;
  motivoConsulta: FormControl<CitaMedicaFormRawValue['motivoConsulta']>;
  precioConsulta: FormControl<CitaMedicaFormRawValue['precioConsulta']>;
  estado: FormControl<CitaMedicaFormRawValue['estado']>;
  fechaHoraLlegada: FormControl<CitaMedicaFormRawValue['fechaHoraLlegada']>;
  observacionCancelacion: FormControl<CitaMedicaFormRawValue['observacionCancelacion']>;
  fechaCreacion: FormControl<CitaMedicaFormRawValue['fechaCreacion']>;
  usuarioCreacion: FormControl<CitaMedicaFormRawValue['usuarioCreacion']>;
  fechaActualizacion: FormControl<CitaMedicaFormRawValue['fechaActualizacion']>;
  usuarioActualizacion: FormControl<CitaMedicaFormRawValue['usuarioActualizacion']>;
  paciente: FormControl<CitaMedicaFormRawValue['paciente']>;
  medico: FormControl<CitaMedicaFormRawValue['medico']>;
  especialidad: FormControl<CitaMedicaFormRawValue['especialidad']>;
};

export type CitaMedicaFormGroup = FormGroup<CitaMedicaFormGroupContent>;

@Service()
export class CitaMedicaFormService {
  createCitaMedicaFormGroup(citaMedica?: CitaMedicaFormGroupInput): CitaMedicaFormGroup {
    const citaMedicaRawValue = this.convertCitaMedicaToCitaMedicaRawValue({
      ...this.getFormDefaults(),
      ...(citaMedica ?? { id: null }),
    });

    return new FormGroup<CitaMedicaFormGroupContent>({
      id: new FormControl(
        { value: citaMedicaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigoCita: new FormControl(citaMedicaRawValue.codigoCita, {
        validators: [
          Validators.required,
          Validators.pattern('^CJN-[0-9]{4}-[0-9]{4}$'), // NOSONAR
        ],
      }),
      fechaHoraCita: new FormControl(citaMedicaRawValue.fechaHoraCita, {
        validators: [Validators.required],
      }),
      motivoConsulta: new FormControl(citaMedicaRawValue.motivoConsulta, {
        validators: [Validators.maxLength(500)],
      }),
      precioConsulta: new FormControl(citaMedicaRawValue.precioConsulta, {
        validators: [Validators.required, Validators.min(0), Validators.max(99999)],
      }),
      estado: new FormControl(citaMedicaRawValue.estado, {
        validators: [Validators.required],
      }),
      fechaHoraLlegada: new FormControl(citaMedicaRawValue.fechaHoraLlegada),
      observacionCancelacion: new FormControl(citaMedicaRawValue.observacionCancelacion, {
        validators: [Validators.maxLength(500)],
      }),
      fechaCreacion: new FormControl(citaMedicaRawValue.fechaCreacion),
      usuarioCreacion: new FormControl(citaMedicaRawValue.usuarioCreacion, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(citaMedicaRawValue.fechaActualizacion),
      usuarioActualizacion: new FormControl(citaMedicaRawValue.usuarioActualizacion, {
        validators: [Validators.maxLength(50)],
      }),
      paciente: new FormControl(citaMedicaRawValue.paciente, {
        validators: [Validators.required],
      }),
      medico: new FormControl(citaMedicaRawValue.medico, {
        validators: [Validators.required],
      }),
      especialidad: new FormControl(citaMedicaRawValue.especialidad, {
        validators: [Validators.required],
      }),
    });
  }

  getCitaMedica(form: CitaMedicaFormGroup): ICitaMedica | NewCitaMedica {
    return this.convertCitaMedicaRawValueToCitaMedica(form.getRawValue());
  }

  resetForm(form: CitaMedicaFormGroup, citaMedica: CitaMedicaFormGroupInput): void {
    const citaMedicaRawValue = this.convertCitaMedicaToCitaMedicaRawValue({ ...this.getFormDefaults(), ...citaMedica });
    form.reset({
      ...citaMedicaRawValue,
      id: { value: citaMedicaRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): CitaMedicaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHoraCita: currentTime,
      fechaHoraLlegada: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertCitaMedicaRawValueToCitaMedica(
    rawCitaMedica: CitaMedicaFormRawValue | NewCitaMedicaFormRawValue,
  ): ICitaMedica | NewCitaMedica {
    return {
      ...rawCitaMedica,
      fechaHoraCita: dayjs(rawCitaMedica.fechaHoraCita, DATE_TIME_FORMAT),
      fechaHoraLlegada: dayjs(rawCitaMedica.fechaHoraLlegada, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawCitaMedica.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawCitaMedica.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertCitaMedicaToCitaMedicaRawValue(
    citaMedica: ICitaMedica | (Partial<NewCitaMedica> & CitaMedicaFormDefaults),
  ): CitaMedicaFormRawValue | PartialWithRequiredKeyOf<NewCitaMedicaFormRawValue> {
    return {
      ...citaMedica,
      fechaHoraCita: citaMedica.fechaHoraCita ? citaMedica.fechaHoraCita.format(DATE_TIME_FORMAT) : undefined,
      fechaHoraLlegada: citaMedica.fechaHoraLlegada ? citaMedica.fechaHoraLlegada.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: citaMedica.fechaCreacion ? citaMedica.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: citaMedica.fechaActualizacion ? citaMedica.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
