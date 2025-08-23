package com.expedia.hotels.searchresults.helpers;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: TripsIconAnimationUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationConstants;", "", "<init>", "()V", "RingAnimation", "HeartAnimation", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsIconAnimationConstants {
    public static final int $stable = 0;

    @NotNull
    public static final TripsIconAnimationConstants INSTANCE = new TripsIconAnimationConstants();

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationConstants$HeartAnimation;", "", "<init>", "()V", "ANIMATION_TRANSLATION_DURATION", "", "ANIMATION_TRANSLATION_DELAY", "ANIMATION_SCALE_DURATION", "ANIMATION_FADE_IN_DURATION", "initialState", "Lcom/expedia/hotels/searchresults/helpers/TripsIconHeartAnimation;", "getInitialState", "()Lcom/expedia/hotels/searchresults/helpers/TripsIconHeartAnimation;", "finalState", "getFinalState", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class HeartAnimation {
        public static final int $stable = 0;
        public static final int ANIMATION_FADE_IN_DURATION = 200;
        public static final int ANIMATION_SCALE_DURATION = 100;
        public static final int ANIMATION_TRANSLATION_DELAY = 600;
        public static final int ANIMATION_TRANSLATION_DURATION = 400;

        @NotNull
        public static final HeartAnimation INSTANCE = new HeartAnimation();

        @NotNull
        private static final TripsIconHeartAnimation initialState = new TripsIconHeartAnimation(1.0f, 0.0f, 0.0f, C42759h.m134762p(80));

        @NotNull
        private static final TripsIconHeartAnimation finalState = new TripsIconHeartAnimation(1.2f, 1.0f, 1.0f, 0.0f);

        private HeartAnimation() {
        }

        @NotNull
        public final TripsIconHeartAnimation getFinalState() {
            return finalState;
        }

        @NotNull
        public final TripsIconHeartAnimation getInitialState() {
            return initialState;
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationConstants$RingAnimation;", "", "<init>", "()V", "", "ANIMATION_SCALE_DURATION", "I", "ANIMATION_SCALE_DELAY", "ANIMATION_ROTATION_DURATION", "ANIMATION_ROTATION_ITERATIONS", "ANIMATED_BORDER_DURATION", "Ll2/h;", "ANIMATION_BORDER_STROKE_WIDTH", "F", "getANIMATION_BORDER_STROKE_WIDTH-D9Ej5fM", "()F", "ANIMATION_BORDER_STROKE_INSET", "getANIMATION_BORDER_STROKE_INSET-D9Ej5fM", "Lcom/expedia/hotels/searchresults/helpers/TripsIconRingAnimation;", "initialState", "Lcom/expedia/hotels/searchresults/helpers/TripsIconRingAnimation;", "getInitialState", "()Lcom/expedia/hotels/searchresults/helpers/TripsIconRingAnimation;", "finalState", "getFinalState", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class RingAnimation {
        public static final int $stable = 0;
        public static final int ANIMATED_BORDER_DURATION = 600;
        public static final int ANIMATION_ROTATION_DURATION = 125;
        public static final int ANIMATION_ROTATION_ITERATIONS = 3;
        public static final int ANIMATION_SCALE_DELAY = 500;
        public static final int ANIMATION_SCALE_DURATION = 200;

        @NotNull
        public static final RingAnimation INSTANCE = new RingAnimation();
        private static final float ANIMATION_BORDER_STROKE_WIDTH = C42759h.m134762p(2);
        private static final float ANIMATION_BORDER_STROKE_INSET = C42759h.m134762p(4);

        @NotNull
        private static final TripsIconRingAnimation initialState = new TripsIconRingAnimation(1.0f, 0.0f);

        @NotNull
        private static final TripsIconRingAnimation finalState = new TripsIconRingAnimation(1.7f, 25.0f);

        private RingAnimation() {
        }

        /* renamed from: getANIMATION_BORDER_STROKE_INSET-D9Ej5fM, reason: not valid java name */
        public final float m280000getANIMATION_BORDER_STROKE_INSETD9Ej5fM() {
            return ANIMATION_BORDER_STROKE_INSET;
        }

        /* renamed from: getANIMATION_BORDER_STROKE_WIDTH-D9Ej5fM, reason: not valid java name */
        public final float m280001getANIMATION_BORDER_STROKE_WIDTHD9Ej5fM() {
            return ANIMATION_BORDER_STROKE_WIDTH;
        }

        @NotNull
        public final TripsIconRingAnimation getFinalState() {
            return finalState;
        }

        @NotNull
        public final TripsIconRingAnimation getInitialState() {
            return initialState;
        }
    }

    private TripsIconAnimationConstants() {
    }
}
