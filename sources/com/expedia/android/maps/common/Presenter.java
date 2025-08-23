package com.expedia.android.maps.common;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;

/* compiled from: Presenter.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000bH\u0017R\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00018\u00008TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/android/maps/common/Presenter;", "VIEW_T", "", "<init>", "()V", "viewInternal", "Ljava/lang/Object;", "view", "getView", "()Ljava/lang/Object;", "bindView", "", "(Ljava/lang/Object;)V", "unbindView", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class Presenter<VIEW_T> {
    public static final int $stable = 8;
    private VIEW_T viewInternal;

    public void bindView(VIEW_T view) {
        this.viewInternal = view;
    }

    public VIEW_T getView() {
        return this.viewInternal;
    }

    public void unbindView() {
        this.viewInternal = null;
    }
}
