package ly1;

import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: WishlistToggleUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lly1/k0;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lly1/k0$a;", "Lly1/k0$b;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.k0 */
/* loaded from: classes18.dex */
public abstract class AbstractC45640k0 {

    /* compiled from: WishlistToggleUtil.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lly1/k0$a;", "Lly1/k0;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lmd0/u40;", "contextInput", "<init>", "(Ljava/lang/String;Lmd0/u40;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u40;", "()Lmd0/u40;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ly1.k0$a, reason: from toString */
    public static final /* data */ class ToggleAction extends AbstractC45640k0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String placeId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContextInput contextInput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleAction(@NotNull String placeId, @NotNull ContextInput contextInput) {
            super(null);
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            this.placeId = placeId;
            this.contextInput = contextInput;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ContextInput getContextInput() {
            return this.contextInput;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleAction)) {
                return false;
            }
            ToggleAction toggleAction = (ToggleAction) other;
            return Intrinsics.m123810e(this.placeId, toggleAction.placeId) && Intrinsics.m123810e(this.contextInput, toggleAction.contextInput);
        }

        public int hashCode() {
            return (this.placeId.hashCode() * 31) + this.contextInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToggleAction(placeId=" + this.placeId + ", contextInput=" + this.contextInput + ")";
        }
    }

    /* compiled from: WishlistToggleUtil.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lly1/k0$b;", "Lly1/k0;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lmd0/u40;", "contextInput", "Lly1/q0;", "handler", "<init>", "(Ljava/lang/String;Lmd0/u40;Lly1/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/u40;", "()Lmd0/u40;", "Lly1/q0;", "()Lly1/q0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ly1.k0$b, reason: from toString */
    public static final /* data */ class ToolbarAction extends AbstractC45640k0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String placeId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContextInput contextInput;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelGuideToolbarHandler handler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolbarAction(@NotNull String placeId, @NotNull ContextInput contextInput, @NotNull TravelGuideToolbarHandler handler) {
            super(null);
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.placeId = placeId;
            this.contextInput = contextInput;
            this.handler = handler;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ContextInput getContextInput() {
            return this.contextInput;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TravelGuideToolbarHandler getHandler() {
            return this.handler;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolbarAction)) {
                return false;
            }
            ToolbarAction toolbarAction = (ToolbarAction) other;
            return Intrinsics.m123810e(this.placeId, toolbarAction.placeId) && Intrinsics.m123810e(this.contextInput, toolbarAction.contextInput) && Intrinsics.m123810e(this.handler, toolbarAction.handler);
        }

        public int hashCode() {
            return (((this.placeId.hashCode() * 31) + this.contextInput.hashCode()) * 31) + this.handler.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolbarAction(placeId=" + this.placeId + ", contextInput=" + this.contextInput + ", handler=" + this.handler + ")";
        }
    }

    public /* synthetic */ AbstractC45640k0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC45640k0() {
    }
}
