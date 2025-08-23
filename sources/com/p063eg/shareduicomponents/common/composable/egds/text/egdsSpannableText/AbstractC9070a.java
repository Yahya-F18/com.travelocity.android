package com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSpannableText.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a$a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.a */
/* loaded from: classes18.dex */
public abstract class AbstractC9070a {

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a$a;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a;", "Lke/s3;", "link", "<init>", "(Lke/s3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/s3;", "()Lke/s3;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.a$a */
    public static final class a extends AbstractC9070a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final UiLinkAction link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull UiLinkAction link) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getLink() {
            return this.link;
        }
    }

    public /* synthetic */ AbstractC9070a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC9070a() {
    }
}
