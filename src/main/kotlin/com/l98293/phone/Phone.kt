package com.l98293.phone

import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

/**
 * Validates that a phone number is valid for the given region,
 * using the **ISO 3166-1** region code and Google's libphonenumber.
 *
 * `null` and empty values are treated as valid.
 * To reject them, combine this annotation with `@NotEmpty` or `@NotBlank`.
 *
 * @property message error message used when validation fails.
 * @property region region whose numbering plan is used for validation.
 * @property format accepted number formats. Any one match is enough. Defaults to [Format.ANY]. Changed to an array in 3.0.0.
 * @property type accepted phone types. Any one match is enough. Defaults to [PhoneType.ANY]. Added in 3.0.0.
 * @property groups validation groups this constraint belongs to.
 * @property payload payload for clients of the Bean Validation API.
 * @since 1.0.0
 * @author L98293
 * @see Region
 * @see Format
 * @see PhoneType
 * @see <a href="https://github.com/google/libphonenumber">libphonenumber</a>
 */
@MustBeDocumented
@Constraint(validatedBy = [PhoneValidator::class])
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.FIELD, AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
annotation class Phone(
    val message: String = "Invalid number format",
    val region: Region,
    val format: Array<Format> = [Format.ANY],
    val type: Array<PhoneType> = [PhoneType.ANY],
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)