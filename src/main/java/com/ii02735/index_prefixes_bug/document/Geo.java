package com.ii02735.index_prefixes_bug.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.IndexPrefixes;

@Document(indexName = "geo")
public class Geo {
    
    @Id
    private String id;

    @Field(type = FieldType.Text, indexPrefixes = @IndexPrefixes(minChars = 2, maxChars = 10))
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
