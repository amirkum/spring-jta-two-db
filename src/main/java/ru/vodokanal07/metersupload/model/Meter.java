package ru.vodokanal07.metersupload.model;

public record Meter(
        long id,
        int terminalId,
        String accountNumber,
        String period,
        String serviceId,
        String serviceName,
        String meterId,
        String meterName,
        int startValue,
        int currentValue,
        String dateValue
) {
}
