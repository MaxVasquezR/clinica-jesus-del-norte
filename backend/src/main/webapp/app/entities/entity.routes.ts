import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'rol',
    title: 'citasyncApp.rol.home.title',
    loadChildren: () => import('./rol/rol.routes'),
  },
  {
    path: 'usuario',
    title: 'citasyncApp.usuario.home.title',
    loadChildren: () => import('./usuario/usuario.routes'),
  },
  {
    path: 'persona',
    title: 'citasyncApp.persona.home.title',
    loadChildren: () => import('./persona/persona.routes'),
  },
  {
    path: 'aseguradora',
    title: 'citasyncApp.aseguradora.home.title',
    loadChildren: () => import('./aseguradora/aseguradora.routes'),
  },
  {
    path: 'paciente',
    title: 'citasyncApp.paciente.home.title',
    loadChildren: () => import('./paciente/paciente.routes'),
  },
  {
    path: 'especialidad',
    title: 'citasyncApp.especialidad.home.title',
    loadChildren: () => import('./especialidad/especialidad.routes'),
  },
  {
    path: 'medico',
    title: 'citasyncApp.medico.home.title',
    loadChildren: () => import('./medico/medico.routes'),
  },
  {
    path: 'medico-especialidad',
    title: 'citasyncApp.medicoEspecialidad.home.title',
    loadChildren: () => import('./medico-especialidad/medico-especialidad.routes'),
  },
  {
    path: 'horario-medico',
    title: 'citasyncApp.horarioMedico.home.title',
    loadChildren: () => import('./horario-medico/horario-medico.routes'),
  },
  {
    path: 'cita-medica',
    title: 'citasyncApp.citaMedica.home.title',
    loadChildren: () => import('./cita-medica/cita-medica.routes'),
  },
  {
    path: 'historial-cita',
    title: 'citasyncApp.historialCita.home.title',
    loadChildren: () => import('./historial-cita/historial-cita.routes'),
  },
  {
    path: 'triaje',
    title: 'citasyncApp.triaje.home.title',
    loadChildren: () => import('./triaje/triaje.routes'),
  },
  {
    path: 'atencion-medica',
    title: 'citasyncApp.atencionMedica.home.title',
    loadChildren: () => import('./atencion-medica/atencion-medica.routes'),
  },
  {
    path: 'cie-10',
    title: 'citasyncApp.cie10.home.title',
    loadChildren: () => import('./cie-10/cie-10.routes'),
  },
  {
    path: 'atencion-diagnostico',
    title: 'citasyncApp.atencionDiagnostico.home.title',
    loadChildren: () => import('./atencion-diagnostico/atencion-diagnostico.routes'),
  },
  {
    path: 'receta-detalle',
    title: 'citasyncApp.recetaDetalle.home.title',
    loadChildren: () => import('./receta-detalle/receta-detalle.routes'),
  },
  {
    path: 'pago-transaccion',
    title: 'citasyncApp.pagoTransaccion.home.title',
    loadChildren: () => import('./pago-transaccion/pago-transaccion.routes'),
  },
  // jhipster-needle-add-entity-route - JHipster will add entity modules routes here
];

export default routes;
