/* generated using openapi-typescript-codegen -- do not edit */
/* istanbul ignore file */
/* tslint:disable */
/* eslint-disable */
import type { Partner } from '../models/Partner';
import type { PartnerRoleAssignment } from '../models/PartnerRoleAssignment';
import type { Role } from '../models/Role';
import type { CancelablePromise } from '../core/CancelablePromise';
import { OpenAPI } from '../core/OpenAPI';
import { request as __request } from '../core/request';
export class DefaultService {
    /**
     * Partner anlegen
     * @param requestBody
     * @returns any Partner erfolgreich erstellt
     * @throws ApiError
     */
    public static createPartner(
        requestBody: Partner,
    ): CancelablePromise<any> {
        return __request(OpenAPI, {
            method: 'POST',
            url: '/partners',
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Liste aller Partner abrufen
     * @returns Partner Erfolgreiche Antwort
     * @throws ApiError
     */
    public static listPartners(): CancelablePromise<Array<Partner>> {
        return __request(OpenAPI, {
            method: 'GET',
            url: '/partners',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Details eines Partners abrufen
     * @param id
     * @returns Partner Erfolgreiche Antwort
     * @throws ApiError
     */
    public static getPartner(
        id: string,
    ): CancelablePromise<Partner> {
        return __request(OpenAPI, {
            method: 'GET',
            url: '/partners/{id}',
            path: {
                'id': id,
            },
            errors: {
                404: `Ressource nicht gefunden`,
            },
        });
    }
    /**
     * Partnerdaten vollständig aktualisieren
     * @param id
     * @param requestBody
     * @returns any Partner erfolgreich aktualisiert
     * @throws ApiError
     */
    public static updatePartner(
        id: string,
        requestBody: Partner,
    ): CancelablePromise<any> {
        return __request(OpenAPI, {
            method: 'PUT',
            url: '/partners/{id}',
            path: {
                'id': id,
            },
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Partnerdaten teilweise aktualisieren
     * @param id
     * @param requestBody
     * @returns any Partner erfolgreich aktualisiert
     * @throws ApiError
     */
    public static patchPartner(
        id: string,
        requestBody: Record<string, any>,
    ): CancelablePromise<any> {
        return __request(OpenAPI, {
            method: 'PATCH',
            url: '/partners/{id}',
            path: {
                'id': id,
            },
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Partner löschen
     * @param id
     * @returns void
     * @throws ApiError
     */
    public static deletePartner(
        id: string,
    ): CancelablePromise<void> {
        return __request(OpenAPI, {
            method: 'DELETE',
            url: '/partners/{id}',
            path: {
                'id': id,
            },
            errors: {
                404: `Ressource nicht gefunden`,
            },
        });
    }
    /**
     * Rollen eines Partners abrufen
     * @param id
     * @returns Role Erfolgreiche Antwort
     * @throws ApiError
     */
    public static getPartnerRoles(
        id: string,
    ): CancelablePromise<Array<Role>> {
        return __request(OpenAPI, {
            method: 'GET',
            url: '/partners/{id}/roles',
            path: {
                'id': id,
            },
            errors: {
                404: `Ressource nicht gefunden`,
            },
        });
    }
    /**
     * Rolle zu einem Partner hinzufügen
     * @param id
     * @param requestBody
     * @returns void
     * @throws ApiError
     */
    public static addRoleToPartner(
        id: string,
        requestBody: PartnerRoleAssignment,
    ): CancelablePromise<void> {
        return __request(OpenAPI, {
            method: 'POST',
            url: '/partners/{id}/roles',
            path: {
                'id': id,
            },
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
                404: `Ressource nicht gefunden`,
            },
        });
    }
    /**
     * Rolle von einem Partner entfernen
     * @param id
     * @param roleId
     * @returns void
     * @throws ApiError
     */
    public static removeRoleFromPartner(
        id: string,
        roleId: string,
    ): CancelablePromise<void> {
        return __request(OpenAPI, {
            method: 'DELETE',
            url: '/partners/{id}/roles/{roleId}',
            path: {
                'id': id,
                'roleId': roleId,
            },
            errors: {
                404: `Ressource nicht gefunden`,
            },
        });
    }
    /**
     * Rolle anlegen
     * @param requestBody
     * @returns any Rolle erfolgreich erstellt
     * @throws ApiError
     */
    public static createRole(
        requestBody: Role,
    ): CancelablePromise<any> {
        return __request(OpenAPI, {
            method: 'POST',
            url: '/roles',
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Liste aller Rollen abrufen
     * @returns Role Erfolgreiche Antwort
     * @throws ApiError
     */
    public static listRoles(): CancelablePromise<Array<Role>> {
        return __request(OpenAPI, {
            method: 'GET',
            url: '/roles',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Details einer Rolle abrufen
     * @param id
     * @returns Role Erfolgreiche Antwort
     * @throws ApiError
     */
    public static getRole(
        id: string,
    ): CancelablePromise<Role> {
        return __request(OpenAPI, {
            method: 'GET',
            url: '/roles/{id}',
            path: {
                'id': id,
            },
            errors: {
                404: `Ressource nicht gefunden`,
            },
        });
    }
    /**
     * Rollendaten vollständig aktualisieren
     * @param id
     * @param requestBody
     * @returns any Rolle erfolgreich aktualisiert
     * @throws ApiError
     */
    public static updateRole(
        id: string,
        requestBody: Role,
    ): CancelablePromise<any> {
        return __request(OpenAPI, {
            method: 'PUT',
            url: '/roles/{id}',
            path: {
                'id': id,
            },
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Rollendaten teilweise aktualisieren
     * @param id
     * @param requestBody
     * @returns any Rolle erfolgreich aktualisiert
     * @throws ApiError
     */
    public static patchRole(
        id: string,
        requestBody: Record<string, any>,
    ): CancelablePromise<any> {
        return __request(OpenAPI, {
            method: 'PATCH',
            url: '/roles/{id}',
            path: {
                'id': id,
            },
            body: requestBody,
            mediaType: 'application/json',
            errors: {
                400: `Ungültige Anfrage`,
            },
        });
    }
    /**
     * Rolle löschen
     * @param id
     * @returns void
     * @throws ApiError
     */
    public static deleteRole(
        id: string,
    ): CancelablePromise<void> {
        return __request(OpenAPI, {
            method: 'DELETE',
            url: '/roles/{id}',
            path: {
                'id': id,
            },
            errors: {
                404: `Ressource nicht gefunden`,
            },
        });
    }
}
