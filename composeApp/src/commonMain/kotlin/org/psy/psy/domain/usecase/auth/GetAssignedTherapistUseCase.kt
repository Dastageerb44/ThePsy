package org.psy.psy.domain.usecase.auth

import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.data.repository.AuthRepositoryFirebase
import org.psy.psy.domain.model.User

class GetAssignedTherapistUseCase(private val localStorageService: LocalStorageService,
    val authRepositoryFirebase: AuthRepositoryFirebase

) {


    operator fun  invoke(therapistId: String) : User {

        if (localStorageService.getMatchedTherapist() != null) {

          return  localStorageService.getMatchedTherapist()

        }
    }

}