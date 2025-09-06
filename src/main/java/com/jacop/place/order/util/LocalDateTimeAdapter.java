package com.jacop.place.order.util;

import com.google.gson.*;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeAdapter implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {

    public JsonElement serialize(LocalDateTime date, Type typeOfSrc, JsonSerializationContext context) {
        return new JsonPrimitive(date.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    @Override
    public LocalDateTime deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        try {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            JsonObject dateObject = jsonObject.getAsJsonObject("date");
            JsonObject timeObject = jsonObject.getAsJsonObject("time");

            return LocalDateTime.of(
                    dateObject.get("year").getAsInt(),
                    dateObject.get("month").getAsInt(),
                    dateObject.get("day").getAsInt(),
                    timeObject.get("hour").getAsInt(),
                    timeObject.get("minute").getAsInt(),
                    timeObject.get("second").getAsInt()
            );
        } catch (Exception e) {
            return null;
        }
    }
}