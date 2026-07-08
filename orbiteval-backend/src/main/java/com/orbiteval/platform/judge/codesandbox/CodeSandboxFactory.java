package com.orbiteval.platform.judge.codesandbox;

import com.orbiteval.platform.judge.codesandbox.Impl.ExampleCodeSandbox;
import com.orbiteval.platform.judge.codesandbox.Impl.RemoteCodeSandbox;
import com.orbiteval.platform.judge.codesandbox.Impl.ThirdPartyCodeSandbox;

public class CodeSandboxFactory {
       public static CodeSandbox newInstance(String type) {
           return switch (type) {
               case "example" -> new ExampleCodeSandbox();
               case "remote" -> new RemoteCodeSandbox();
               case "thirdParty" -> new ThirdPartyCodeSandbox();
               default -> new ExampleCodeSandbox();
           };
       }
}
