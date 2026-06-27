package com.ii02735.index_prefixes_bug.repository;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.ii02735.index_prefixes_bug.document.Geo;

public interface GeoRepository extends ElasticsearchRepository<Geo, String> {

    List<Geo> findByCodeStartingWith(String prefix);
}