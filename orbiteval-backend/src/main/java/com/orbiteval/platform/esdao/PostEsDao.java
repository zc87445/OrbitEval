package com.orbiteval.platform.esdao;

import com.orbiteval.platform.model.dto.post.PostEsDTO;
import java.util.List;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

/**
 * 帖子 ES 操作
 *
 * @author <a href="https://github.com/zc87445/OrbitEval">OrbitEval Team</a>
 * @from <a href="https://github.com/zc87445/OrbitEval">OrbitEval</a>
 */
public interface PostEsDao extends ElasticsearchRepository<PostEsDTO, Long> {

    List<PostEsDTO> findByUserId(Long userId);
}