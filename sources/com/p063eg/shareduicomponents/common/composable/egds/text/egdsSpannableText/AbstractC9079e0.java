package com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsInlineLink;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSpannableText.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "", "<init>", "()V", "b", PhoneLaunchActivity.TAG, "h", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "d", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$a;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$b;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$c;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$d;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$e;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$f;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$g;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$h;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0 */
/* loaded from: classes18.dex */
public abstract class AbstractC9079e0 {

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$a;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/c4;", "data", "<init>", "(Lge/c4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/c4;", "()Lge/c4;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$a */
    public static final class a extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsGraphicText data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull EgdsGraphicText data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$b;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/g4;", "data", "<init>", "(Lge/g4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/g4;", "()Lge/g4;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$b */
    public static final class b extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsHeading data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull EgdsHeading data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$c;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/l4;", "data", "<init>", "(Lge/l4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/l4;", "()Lge/l4;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$c */
    public static final class c extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsIconText data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull EgdsIconText data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsIconText getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$d;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/y4;", "data", "<init>", "(Lge/y4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/y4;", "()Lge/y4;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$d */
    public static final class d extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsInlineLink data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull EgdsInlineLink data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$e;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/i6;", "data", "<init>", "(Lge/i6;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/i6;", "()Lge/i6;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$e */
    public static final class e extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsParagraph data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull EgdsParagraph data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsParagraph getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$f;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/p6;", "data", "<init>", "(Lge/p6;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/p6;", "()Lge/p6;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$f */
    public static final class f extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsPlainText data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull EgdsPlainText data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$g;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/x7;", "data", "<init>", "(Lge/x7;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/x7;", "()Lge/x7;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$g */
    public static final class g extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsStandardLink data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull EgdsStandardLink data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardLink getData() {
            return this.data;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$h;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "Lge/c9;", "data", "<init>", "(Lge/c9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/c9;", "()Lge/c9;", "setData", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$h */
    public static final class h extends AbstractC9079e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EgdsStylizedText data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull EgdsStylizedText data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getData() {
            return this.data;
        }
    }

    public /* synthetic */ AbstractC9079e0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC9079e0() {
    }
}
