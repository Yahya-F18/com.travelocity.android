package com.expedia.android.maps.presenter;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.common.ExternalAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapContract.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/EGMapExternalAction;", "Lcom/expedia/android/maps/common/ExternalAction;", "<init>", "()V", "ClearSelectedMapFeature", "Lcom/expedia/android/maps/presenter/EGMapExternalAction$ClearSelectedMapFeature;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class EGMapExternalAction implements ExternalAction {
    public static final int $stable = 0;

    /* compiled from: EGMapContract.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/EGMapExternalAction$ClearSelectedMapFeature;", "Lcom/expedia/android/maps/presenter/EGMapExternalAction;", "<init>", "()V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ClearSelectedMapFeature extends EGMapExternalAction {
        public static final int $stable = 0;

        @NotNull
        public static final ClearSelectedMapFeature INSTANCE = new ClearSelectedMapFeature();

        private ClearSelectedMapFeature() {
            super(null);
        }
    }

    public /* synthetic */ EGMapExternalAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EGMapExternalAction() {
    }
}
