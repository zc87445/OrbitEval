package com.orbiteval.platform.judge.codesandbox.Impl;

import com.orbiteval.platform.judge.codesandbox.CodeSandbox;
import com.orbiteval.platform.judge.codesandbox.model.ExecuteCodeRequest;
import com.orbiteval.platform.judge.codesandbox.model.ExecuteCodeResponse;
import com.orbiteval.platform.model.dto.questionsubmit.JudgeInfo;
import com.orbiteval.platform.model.enums.JudgeInfoMessageEnum;
import com.orbiteval.platform.model.enums.QuestionSubmitStatusEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 示例代码沙箱（仅为了跑通业务流程）
 */
@Slf4j
public class ExampleCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest) {
        List<String> inputList = executeCodeRequest.getInputList();
        ExecuteCodeResponse executeCodeResponse = new ExecuteCodeResponse();
        executeCodeResponse.setOutputList(inputList);
        executeCodeResponse.setMessage("测试执行成功");
        executeCodeResponse.setStatus(QuestionSubmitStatusEnum.SUCCEED.getValue());
        JudgeInfo judgeInfo = new JudgeInfo();
        judgeInfo.setMessage(JudgeInfoMessageEnum.ACCEPTED.getText());
        judgeInfo.setMemory(100L);
        judgeInfo.setTime(100L);
        executeCodeResponse.setJudgeInfo(judgeInfo);
        return executeCodeResponse;
    }
}
