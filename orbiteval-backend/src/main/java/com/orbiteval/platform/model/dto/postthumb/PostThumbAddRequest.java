package com.orbiteval.platform.model.dto.postthumb;

import java.io.Serializable;
import lombok.Data;

/**
 * 帖子点赞请求
 *
 * @author <a href="https://github.com/zc87445/OrbitEval">OrbitEval Team</a>
 * @from <a href="https://github.com/zc87445/OrbitEval">OrbitEval</a>
 */
@Data
public class PostThumbAddRequest implements Serializable {

    /**
     * 帖子 id
     */
    private Long postId;

    private static final long serialVersionUID = 1L;
}