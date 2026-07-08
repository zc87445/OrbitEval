package com.orbiteval.platform.judge.codesandbox;


import com.orbiteval.platform.judge.codesandbox.model.ExecuteCodeRequest;
import com.orbiteval.platform.judge.codesandbox.model.ExecuteCodeResponse;

public interface CodeSandbox {

     ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest);


}
