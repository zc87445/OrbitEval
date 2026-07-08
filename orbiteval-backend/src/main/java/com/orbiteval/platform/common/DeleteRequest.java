package com.orbiteval.platform.common;

import java.io.Serializable;
import lombok.Data;

/**
 * 删除请求
 *
 * @author <a href="https://github.com/zc87445/OrbitEval">OrbitEval Team</a>
 * @from <a href="https://github.com/zc87445/OrbitEval">OrbitEval</a>
 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}