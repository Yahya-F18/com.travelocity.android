package com.expedia.bookings.androidcommon.animation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AlphaCalculator.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/AlphaCalculator;", "", "<init>", "()V", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AlphaCalculator {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AlphaCalculator.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/AlphaCalculator$Companion;", "", "<init>", "()V", "fadeInAlpha", "", "startPoint", "endPoint", "currentPoint", "fadeOutAlpha", "getBoundedAlpha", "alpha", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final float getBoundedAlpha(float alpha) {
            if (alpha > 1.0f) {
                return 1.0f;
            }
            if (alpha < 0.0f) {
                return 0.0f;
            }
            return alpha;
        }

        public final float fadeInAlpha(float startPoint, float endPoint, float currentPoint) {
            return getBoundedAlpha((currentPoint - startPoint) / (endPoint - startPoint));
        }

        public final float fadeOutAlpha(float startPoint, float endPoint, float currentPoint) {
            return getBoundedAlpha((endPoint - currentPoint) / (endPoint - startPoint));
        }

        private Companion() {
        }
    }
}
