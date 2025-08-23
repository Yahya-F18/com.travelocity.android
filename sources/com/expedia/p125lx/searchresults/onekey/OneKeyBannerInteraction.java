package com.expedia.p125lx.searchresults.onekey;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyBannerInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction;", "", "<init>", "()V", "NoInteraction", "OneKeyStateToggled", "Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction$NoInteraction;", "Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction$OneKeyStateToggled;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class OneKeyBannerInteraction {
    public static final int $stable = 0;

    /* compiled from: OneKeyBannerInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction$NoInteraction;", "Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction;", "<init>", "()V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class NoInteraction extends OneKeyBannerInteraction {
        public static final int $stable = 0;

        @NotNull
        public static final NoInteraction INSTANCE = new NoInteraction();

        private NoInteraction() {
            super(null);
        }
    }

    /* compiled from: OneKeyBannerInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction$OneKeyStateToggled;", "Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction;", "<init>", "()V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OneKeyStateToggled extends OneKeyBannerInteraction {
        public static final int $stable = 0;

        @NotNull
        public static final OneKeyStateToggled INSTANCE = new OneKeyStateToggled();

        private OneKeyStateToggled() {
            super(null);
        }
    }

    public /* synthetic */ OneKeyBannerInteraction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OneKeyBannerInteraction() {
    }
}
