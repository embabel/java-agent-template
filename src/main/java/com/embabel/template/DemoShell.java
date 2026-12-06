package com.embabel.template;

import com.embabel.agent.api.invocation.AgentInvocation;
import com.embabel.agent.core.AgentPlatform;
import com.embabel.agent.domain.io.UserInput;
import com.embabel.template.agent.WriteAndReviewAgent;
import com.embabel.template.injected.InjectedDemo;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.stereotype.Component;

@Component
record DemoShell(InjectedDemo injectedDemo, AgentPlatform agentPlatform) {

    @Command(description = "Demo")
    String demo() {
        // Illustrate calling an agent programmatically,
        // as most often occurs in real applications.
        var reviewedStory = AgentInvocation
                .create(agentPlatform, WriteAndReviewAgent.ReviewedStory.class)
                .invoke(new UserInput("Tell me a story about caterpillars"));
        return reviewedStory.getContent();
    }

    @Command(description = "Invent an animal")
    String animal() {
        return injectedDemo.inventAnimal().toString();
    }
}
