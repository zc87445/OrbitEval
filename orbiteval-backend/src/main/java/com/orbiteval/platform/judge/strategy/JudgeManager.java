package com.orbiteval.platform.judge.strategy;

import com.orbiteval.platform.judge.strategy.DefaultJudgeStrategy;
import com.orbiteval.platform.judge.strategy.JavaLanguageJudgeStrategy;
import com.orbiteval.platform.judge.strategy.JudgeContext;
import com.orbiteval.platform.judge.strategy.JudgeStrategy;
import com.orbiteval.platform.model.dto.questionsubmit.JudgeInfo;
import com.orbiteval.platform.model.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

/**
 * 判题管理（简化调用）
 */
@Service
public class JudgeManager {

    /**
     * 执行判题
     *
     * @param judgeContext
     * @return
     */
    public JudgeInfo doJudge(JudgeContext judgeContext) {
        QuestionSubmit questionSubmit = judgeContext.getQuestionSubmit();
        String language = questionSubmit.getLanguage();
        JudgeStrategy judgeStrategy = new DefaultJudgeStrategy();
        if ("java".equals(language)) {
            judgeStrategy = new JavaLanguageJudgeStrategy();
        }
        return judgeStrategy.doJudge(judgeContext);
    }

}
