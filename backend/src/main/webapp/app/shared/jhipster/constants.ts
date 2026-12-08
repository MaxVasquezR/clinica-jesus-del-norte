export const MESSAGE_ALERT_HEADER_NAME = 'x-citasyncapp-alert';
export const MESSAGE_ERROR_HEADER_NAME = 'x-citasyncapp-error';
export const MESSAGE_PARAM_HEADER_NAME = 'x-citasyncapp-params';

export const AUTHENTICATION_TOKEN_KEY = 'jhi-authenticationToken';

// Roles de la entidad Rol: ROLE_ + nombre (el CRUD de JHipster es solo para ADMINISTRADOR).
export enum Authority {
  ADMIN = 'ROLE_ADMINISTRADOR',
  USER = 'ROLE_USER',
}
