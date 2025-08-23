package vn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import un2.InputFieldModel;
import un2.TravelerQAFeedbackRequestModel;

/* compiled from: TravelerQAState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000f\u0015\u0013BU\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u000f\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d\u0082\u0001\u0003\u001e\u001f ¨\u0006!"}, m122960d2 = {"Lvn2/b;", "", "", "isOverlay", "", "noResultsMessage", "showOverlayDivider", "showOverlayDescription", "Lun2/a;", "inputFieldModel", "Lun2/b;", "aiFeedbackRequestModel", "reviewsFeedbackRequestModel", "<init>", "(ZLjava/lang/String;ZZLun2/a;Lun2/b;Lun2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "g", "()Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "d", "e", "Lun2/a;", "()Lun2/a;", "Lun2/b;", "()Lun2/b;", "Lvn2/b$a;", "Lvn2/b$b;", "Lvn2/b$c;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vn2.b */
/* loaded from: classes2.dex */
public abstract class AbstractC78111b {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isOverlay;

    /* renamed from: b, reason: from kotlin metadata */
    public final String noResultsMessage;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean showOverlayDivider;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean showOverlayDescription;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InputFieldModel inputFieldModel;

    /* renamed from: f, reason: from kotlin metadata */
    public final TravelerQAFeedbackRequestModel aiFeedbackRequestModel;

    /* renamed from: g, reason: from kotlin metadata */
    public final TravelerQAFeedbackRequestModel reviewsFeedbackRequestModel;

    /* compiled from: TravelerQAState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJY\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lvn2/b$a;", "Lvn2/b;", "", "isOverlay", "", "noResultsMessage", "showOverlayDivider", "showOverlayDescription", "Lun2/a;", "inputFieldModel", "Lun2/b;", "aiFeedbackRequestModel", "reviewsFeedbackRequestModel", "<init>", "(ZLjava/lang/String;ZZLun2/a;Lun2/b;Lun2/b;)V", "inputFieldText", "h", "(ZLjava/lang/String;Lun2/a;ZZLun2/b;Lun2/b;)Lvn2/b$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn2.b$a */
    public static final class a extends AbstractC78111b {
        public a() {
            this(false, null, false, false, null, null, null, 127, null);
        }

        /* renamed from: i */
        public static /* synthetic */ a m245402i(a aVar, boolean z14, String str, InputFieldModel inputFieldModel, boolean z15, boolean z16, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = aVar.getIsOverlay();
            }
            if ((i14 & 2) != 0) {
                str = aVar.getNoResultsMessage();
            }
            if ((i14 & 4) != 0) {
                inputFieldModel = aVar.getInputFieldModel();
            }
            if ((i14 & 8) != 0) {
                z15 = aVar.getShowOverlayDivider();
            }
            if ((i14 & 16) != 0) {
                z16 = aVar.getShowOverlayDescription();
            }
            if ((i14 & 32) != 0) {
                travelerQAFeedbackRequestModel = aVar.getAiFeedbackRequestModel();
            }
            if ((i14 & 64) != 0) {
                travelerQAFeedbackRequestModel2 = aVar.getReviewsFeedbackRequestModel();
            }
            TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel3 = travelerQAFeedbackRequestModel;
            TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel4 = travelerQAFeedbackRequestModel2;
            boolean z17 = z16;
            InputFieldModel inputFieldModel2 = inputFieldModel;
            return aVar.m245403h(z14, str, inputFieldModel2, z15, z17, travelerQAFeedbackRequestModel3, travelerQAFeedbackRequestModel4);
        }

        @NotNull
        /* renamed from: h */
        public final a m245403h(boolean isOverlay, String noResultsMessage, @NotNull InputFieldModel inputFieldText, boolean showOverlayDivider, boolean showOverlayDescription, TravelerQAFeedbackRequestModel aiFeedbackRequestModel, TravelerQAFeedbackRequestModel reviewsFeedbackRequestModel) {
            Intrinsics.checkNotNullParameter(inputFieldText, "inputFieldText");
            return new a(isOverlay, noResultsMessage, showOverlayDivider, showOverlayDescription, inputFieldText, aiFeedbackRequestModel, reviewsFeedbackRequestModel);
        }

        public /* synthetic */ a(boolean z14, String str, boolean z15, boolean z16, InputFieldModel inputFieldModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? false : z15, (i14 & 8) == 0 ? z16 : false, (i14 & 16) != 0 ? new InputFieldModel(null, null, null, 7, null) : inputFieldModel, (i14 & 32) != 0 ? null : travelerQAFeedbackRequestModel, (i14 & 64) != 0 ? null : travelerQAFeedbackRequestModel2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, String str, boolean z15, boolean z16, @NotNull InputFieldModel inputFieldModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel2) {
            super(z14, str, z15, z16, inputFieldModel, travelerQAFeedbackRequestModel, travelerQAFeedbackRequestModel2, null);
            Intrinsics.checkNotNullParameter(inputFieldModel, "inputFieldModel");
        }
    }

    /* compiled from: TravelerQAState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lvn2/b$b;", "Lvn2/b;", "Lun2/a;", "inputFieldModel", "<init>", "(Lun2/a;)V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn2.b$b */
    public static final class b extends AbstractC78111b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull InputFieldModel inputFieldModel) {
            super(true, null, false, false, inputFieldModel, null, null, 110, null);
            Intrinsics.checkNotNullParameter(inputFieldModel, "inputFieldModel");
        }
    }

    /* compiled from: TravelerQAState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lvn2/b$c;", "Lvn2/b;", "Lun2/a;", "inputFieldModel", "<init>", "(Lun2/a;)V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn2.b$c */
    public static final class c extends AbstractC78111b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull InputFieldModel inputFieldModel) {
            super(true, null, false, false, inputFieldModel, null, null, 110, null);
            Intrinsics.checkNotNullParameter(inputFieldModel, "inputFieldModel");
        }
    }

    public /* synthetic */ AbstractC78111b(boolean z14, String str, boolean z15, boolean z16, InputFieldModel inputFieldModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, str, z15, z16, inputFieldModel, travelerQAFeedbackRequestModel, travelerQAFeedbackRequestModel2);
    }

    /* renamed from: a, reason: from getter */
    public final TravelerQAFeedbackRequestModel getAiFeedbackRequestModel() {
        return this.aiFeedbackRequestModel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InputFieldModel getInputFieldModel() {
        return this.inputFieldModel;
    }

    /* renamed from: c, reason: from getter */
    public final String getNoResultsMessage() {
        return this.noResultsMessage;
    }

    /* renamed from: d, reason: from getter */
    public final TravelerQAFeedbackRequestModel getReviewsFeedbackRequestModel() {
        return this.reviewsFeedbackRequestModel;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowOverlayDescription() {
        return this.showOverlayDescription;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShowOverlayDivider() {
        return this.showOverlayDivider;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsOverlay() {
        return this.isOverlay;
    }

    public AbstractC78111b(boolean z14, String str, boolean z15, boolean z16, InputFieldModel inputFieldModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel2) {
        this.isOverlay = z14;
        this.noResultsMessage = str;
        this.showOverlayDivider = z15;
        this.showOverlayDescription = z16;
        this.inputFieldModel = inputFieldModel;
        this.aiFeedbackRequestModel = travelerQAFeedbackRequestModel;
        this.reviewsFeedbackRequestModel = travelerQAFeedbackRequestModel2;
    }

    public /* synthetic */ AbstractC78111b(boolean z14, String str, boolean z15, boolean z16, InputFieldModel inputFieldModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel, TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? false : z15, (i14 & 8) == 0 ? z16 : false, (i14 & 16) != 0 ? new InputFieldModel(null, null, null, 7, null) : inputFieldModel, (i14 & 32) != 0 ? null : travelerQAFeedbackRequestModel, (i14 & 64) == 0 ? travelerQAFeedbackRequestModel2 : null, null);
    }
}
