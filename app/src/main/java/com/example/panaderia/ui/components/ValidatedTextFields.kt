package com.example.panaderia.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import com.example.panaderia.ui.theme.CafePastel
import com.example.panaderia.ui.theme.Chocolate
import com.example.panaderia.utils.ValidationUtils

/**
 * TextField validado para email
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedEmailField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Email",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    val error = if (showError && value.isNotEmpty()) ValidationUtils.getEmailError(value) else null

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.Email, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * TextField validado para contraseña
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Contraseña",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    var passwordVisible by remember { mutableStateOf(false) }
    val error = if (showError && value.isNotEmpty()) ValidationUtils.getPasswordError(value) else null

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.Lock, contentDescription = null)
        },
        trailingIcon = {
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña"
                )
            }
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * TextField validado para nombre (solo letras)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedNameField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Nombre",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    val error = if (showError && value.isNotEmpty()) ValidationUtils.getNameError(value) else null

    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Solo permitir letras, espacios, tildes y ñ
            if (newValue.isEmpty() || ValidationUtils.isOnlyLetters(newValue)) {
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.Person, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next,
            capitalization = KeyboardCapitalization.Words
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * TextField validado para teléfono (solo números)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedPhoneField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Teléfono",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    val error = if (showError && value.isNotEmpty()) ValidationUtils.getPhoneError(value) else null

    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Solo permitir números y máximo 9 dígitos
            if (newValue.isEmpty() || (ValidationUtils.isOnlyNumbers(newValue) && newValue.length <= 9)) {
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.Phone, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Phone,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        prefix = { Text("+56 9 ") },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * TextField validado para precio (solo números decimales)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedPriceField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Precio",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    val error = if (showError && value.isNotEmpty()) ValidationUtils.getPriceError(value) else null

    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Solo permitir números y un punto decimal
            val regex = Regex("^\\d*\\.?\\d*$")
            if (newValue.isEmpty() || newValue.matches(regex)) {
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.AttachMoney, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        prefix = { Text("$") },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * TextField validado para cantidad/stock (solo números enteros)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedQuantityField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Cantidad",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    val error = if (showError && value.isNotEmpty()) ValidationUtils.getQuantityError(value) else null

    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Solo permitir números enteros
            if (newValue.isEmpty() || ValidationUtils.isOnlyNumbers(newValue)) {
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.Numbers, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * TextField validado para edad
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ValidatedAgeField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Edad",
    enabled: Boolean = true,
    showError: Boolean = true
) {
    val error = if (showError && value.isNotEmpty()) {
        when {
            !ValidationUtils.isOnlyNumbers(value) -> "Solo números"
            !ValidationUtils.isValidAge(value) -> "Edad debe estar entre 1 y 120"
            else -> null
        }
    } else null

    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Solo permitir números hasta 3 dígitos
            if (newValue.isEmpty() || (ValidationUtils.isOnlyNumbers(newValue) && newValue.length <= 3)) {
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        leadingIcon = {
            Icon(Icons.Default.Cake, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        suffix = { Text("años") },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = CafePastel,
            focusedLabelColor = CafePastel,
            cursorColor = CafePastel,
            errorBorderColor = MaterialTheme.colorScheme.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * Componente para mostrar icono del producto
 */
@Composable
fun ProductIcon(
    productName: String,
    modifier: Modifier = Modifier,
    size: androidx.compose.ui.unit.TextUnit = MaterialTheme.typography.headlineLarge.fontSize
) {
    val icon = com.example.panaderia.utils.ProductIconHelper.getIconForProduct(productName)

    Text(
        text = icon,
        fontSize = size,
        modifier = modifier
    )
}

