// src/main/java/com/example/judge/service/CodeEvaluator.java
package com.example.judge.service;

import com.example.judge.model.*;
import org.springframework.stereotype.Service;

import javax.tools.*;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.*;

@Service
public class CodeEvaluator {

    public EvaluationResult evaluate(String userCode, Problem problem) {
        EvaluationResult result = new EvaluationResult();
        List<TestResult> details = new ArrayList<>();

        String fullSource = userCode; // user is expected to send full class Solution code

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            result.setPassed(false);
            result.setError("JavaCompiler not available. Use a JDK, not a JRE.");
            result.setDetails(Collections.emptyList());
            return result;
        }

        String className = "Solution";
        JavaFileObject fileObject = new StringJavaFileObject(className, fullSource);
        StringWriter compileOutput = new StringWriter();
        JavaCompiler.CompilationTask task = compiler.getTask(
                compileOutput, null, null, null, null, Collections.singletonList(fileObject)
        );

        boolean success = task.call();
        if (!success) {
            result.setPassed(false);
            result.setError("Compilation failed:\n" + compileOutput);
            result.setDetails(Collections.emptyList());
            return result;
        }

        try {
            Class<?> clazz = Class.forName(className);
            Method method = Arrays.stream(clazz.getDeclaredMethods())
                    .filter(m -> m.getName().equals(problem.getFunctionName()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Method not found"));

            boolean allPassed = true;
            int i = 1;
            for (TestCase tc : problem.getTests()) {
                TestResult tr = new TestResult();
                tr.setId(i++);
                tr.setInput(tc.getInput());
                tr.setExpected(tc.getOutput());
                try {
                    Object[] args = tc.getInput().values().toArray();
                    Object got = method.invoke(null, args);
                    boolean passed = Objects.equals(got, tc.getOutput());
                    tr.setGot(got);
                    tr.setPassed(passed);
                    if (!passed) allPassed = false;
                } catch (Exception e) {
                    tr.setGot(e.getMessage());
                    tr.setPassed(false);
                    allPassed = false;
                }
                details.add(tr);
            }

            result.setPassed(allPassed);
            result.setError(null);
            result.setDetails(details);
        } catch (Exception e) {
            result.setPassed(false);
            result.setError("Runtime error: " + e.getMessage());
            result.setDetails(Collections.emptyList());
        }

        return result;
    }

    // Helper: source in memory
    static class StringJavaFileObject extends SimpleJavaFileObject {
        private final String src;

        protected StringJavaFileObject(String name, String src) {
            super(URI.create("string:///" + name + Kind.SOURCE.extension), Kind.SOURCE);
            this.src = src;
        }

        @Override
        public CharSequence getCharContent(boolean ignoreEncodingErrors) throws IOException {
            return src;
        }
    }
}