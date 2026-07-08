package com.orbiteval.platform.judge.codesandbox.model;

import com.orbiteval.platform.model.dto.questionsubmit.JudgeInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExecuteCodeResponse {
    private List<String> outputList;
    /**
     * 执行信息
     */
    private  String message;
    /**
     * 判题信息
     */
    private JudgeInfo  judgeInfo;
    /**
     * 状态 0-成功 1-错误
     */
    private Integer status;

}
