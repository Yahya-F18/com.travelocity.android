package com.google.firebase.components;

import hn3.C32502c;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public class DependencyCycleException extends DependencyException {

    /* renamed from: d */
    public final List<C32502c<?>> f63829d;

    public DependencyCycleException(List<C32502c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f63829d = list;
    }
}
