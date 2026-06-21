package com.example.oauth2_api.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKBReader;
import org.locationtech.jts.io.WKBWriter;

@Converter
public class PointToWBConverter implements AttributeConverter<Point, byte[]> {

    private static final WKBWriter WB_WRITER = new WKBWriter(2, true);
    private static final WKBReader WB_READER = new WKBReader();

    @Override
    public byte[] convertToDatabaseColumn(Point point) {

        if(point == null)
            return null;

        return WB_WRITER.write(point);
    }

    @Override
    public Point convertToEntityAttribute(byte[] bytes) {
        if(bytes == null) return null;

        try {
            return (Point) WB_READER.read(bytes);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
