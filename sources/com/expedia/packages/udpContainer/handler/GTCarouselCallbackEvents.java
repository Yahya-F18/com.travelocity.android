package com.expedia.packages.udpContainer.handler;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zh2.AbstractC87370i;

/* compiled from: GTCarouselCallbackEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "", "<init>", "()V", "AddGTtoPackage", "RemoveGTFromPackage", "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents$AddGTtoPackage;", "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents$RemoveGTFromPackage;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class GTCarouselCallbackEvents {
    public static final int $stable = 0;

    /* compiled from: GTCarouselCallbackEvents.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents$AddGTtoPackage;", "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "Lzh2/i$g;", "interaction", "<init>", "(Lzh2/i$g;)V", "Lzh2/i$g;", "getInteraction", "()Lzh2/i$g;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AddGTtoPackage extends GTCarouselCallbackEvents {
        public static final int $stable = AbstractC87370i.SummaryFooterViewButtonAction.f361725e;

        @NotNull
        private final AbstractC87370i.SummaryFooterViewButtonAction interaction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddGTtoPackage(@NotNull AbstractC87370i.SummaryFooterViewButtonAction interaction) {
            super(null);
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        @NotNull
        public final AbstractC87370i.SummaryFooterViewButtonAction getInteraction() {
            return this.interaction;
        }
    }

    /* compiled from: GTCarouselCallbackEvents.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents$RemoveGTFromPackage;", "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "Lzh2/i$g;", "interaction", "<init>", "(Lzh2/i$g;)V", "Lzh2/i$g;", "getInteraction", "()Lzh2/i$g;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RemoveGTFromPackage extends GTCarouselCallbackEvents {
        public static final int $stable = AbstractC87370i.SummaryFooterViewButtonAction.f361725e;

        @NotNull
        private final AbstractC87370i.SummaryFooterViewButtonAction interaction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoveGTFromPackage(@NotNull AbstractC87370i.SummaryFooterViewButtonAction interaction) {
            super(null);
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        @NotNull
        public final AbstractC87370i.SummaryFooterViewButtonAction getInteraction() {
            return this.interaction;
        }
    }

    public /* synthetic */ GTCarouselCallbackEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private GTCarouselCallbackEvents() {
    }
}
