package y93;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import qc3.AbstractC62205g;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62201c;

/* compiled from: EGDSTeamExternalButtonAttributes.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b,\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b-\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b(\u00105R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010!\u001a\u0004\b6\u0010#R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010!\u001a\u0004\b7\u0010#R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b&\u00108\u001a\u0004\b3\u00109R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b,\u00108\u001a\u0004\b0\u00109R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\"\u0010:\u001a\u0004\b \u0010;¨\u0006<"}, m122960d2 = {"Ly93/c;", "", "", "isEnabled", "Lqc3/g;", "size", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "Ly93/b;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lqc3/f;", "imageCorner", "Lqc3/c;", "contentMode", "shouldCache", "showLoader", "Lkotlin/Function0;", "", "onImageLoadSuccess", "onImageLoadError", "alternate", "<init>", "(ZLqc3/g;Ljava/lang/Integer;Ljava/lang/Integer;Ly93/b;Lqc3/f;Lqc3/c;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "l", "()Z", "b", "Lqc3/g;", "j", "()Lqc3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "k", "e", "Ly93/b;", "()Ly93/b;", PhoneLaunchActivity.TAG, "Lqc3/f;", "()Lqc3/f;", "g", "Lqc3/c;", "()Lqc3/c;", "h", "i", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: y93.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTeamExternalButtonAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC62205g size;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer height;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer width;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85124b aspectRatio;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSImageRoundCorner imageCorner;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62201c contentMode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean shouldCache;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean showLoader;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onImageLoadSuccess;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onImageLoadError;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> alternate;

    /* compiled from: EGDSTeamExternalButtonAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: y93.c$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f350466d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSTeamExternalButtonAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: y93.c$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f350467d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    public EGDSTeamExternalButtonAttributes() {
        this(false, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m267642a() {
        return this.alternate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC85124b getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC62201c getContentMode() {
        return this.contentMode;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EGDSImageRoundCorner getImageCorner() {
        return this.imageCorner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamExternalButtonAttributes)) {
            return false;
        }
        EGDSTeamExternalButtonAttributes eGDSTeamExternalButtonAttributes = (EGDSTeamExternalButtonAttributes) other;
        return this.isEnabled == eGDSTeamExternalButtonAttributes.isEnabled && Intrinsics.m123810e(this.size, eGDSTeamExternalButtonAttributes.size) && Intrinsics.m123810e(this.height, eGDSTeamExternalButtonAttributes.height) && Intrinsics.m123810e(this.width, eGDSTeamExternalButtonAttributes.width) && this.aspectRatio == eGDSTeamExternalButtonAttributes.aspectRatio && Intrinsics.m123810e(this.imageCorner, eGDSTeamExternalButtonAttributes.imageCorner) && this.contentMode == eGDSTeamExternalButtonAttributes.contentMode && this.shouldCache == eGDSTeamExternalButtonAttributes.shouldCache && this.showLoader == eGDSTeamExternalButtonAttributes.showLoader && Intrinsics.m123810e(this.onImageLoadSuccess, eGDSTeamExternalButtonAttributes.onImageLoadSuccess) && Intrinsics.m123810e(this.onImageLoadError, eGDSTeamExternalButtonAttributes.onImageLoadError) && Intrinsics.m123810e(this.alternate, eGDSTeamExternalButtonAttributes.alternate);
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m267647f() {
        return this.onImageLoadError;
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m267648g() {
        return this.onImageLoadSuccess;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShouldCache() {
        return this.shouldCache;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isEnabled) * 31) + this.size.hashCode()) * 31;
        Integer num = this.height;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        return ((((((((((((((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.aspectRatio.hashCode()) * 31) + this.imageCorner.hashCode()) * 31) + this.contentMode.hashCode()) * 31) + Boolean.hashCode(this.shouldCache)) * 31) + Boolean.hashCode(this.showLoader)) * 31) + this.onImageLoadSuccess.hashCode()) * 31) + this.onImageLoadError.hashCode()) * 31) + this.alternate.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getShowLoader() {
        return this.showLoader;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final AbstractC62205g getSize() {
        return this.size;
    }

    /* renamed from: k, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "EGDSTeamExternalButtonAttributes(isEnabled=" + this.isEnabled + ", size=" + this.size + ", height=" + this.height + ", width=" + this.width + ", aspectRatio=" + this.aspectRatio + ", imageCorner=" + this.imageCorner + ", contentMode=" + this.contentMode + ", shouldCache=" + this.shouldCache + ", showLoader=" + this.showLoader + ", onImageLoadSuccess=" + this.onImageLoadSuccess + ", onImageLoadError=" + this.onImageLoadError + ", alternate=" + this.alternate + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamExternalButtonAttributes(boolean z14, @NotNull AbstractC62205g size, Integer num, Integer num2, @NotNull EnumC85124b aspectRatio, @NotNull EGDSImageRoundCorner imageCorner, @NotNull EnumC62201c contentMode, boolean z15, boolean z16, @NotNull Function0<Unit> onImageLoadSuccess, @NotNull Function0<Unit> onImageLoadError, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> alternate) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        Intrinsics.checkNotNullParameter(imageCorner, "imageCorner");
        Intrinsics.checkNotNullParameter(contentMode, "contentMode");
        Intrinsics.checkNotNullParameter(onImageLoadSuccess, "onImageLoadSuccess");
        Intrinsics.checkNotNullParameter(onImageLoadError, "onImageLoadError");
        Intrinsics.checkNotNullParameter(alternate, "alternate");
        this.isEnabled = z14;
        this.size = size;
        this.height = num;
        this.width = num2;
        this.aspectRatio = aspectRatio;
        this.imageCorner = imageCorner;
        this.contentMode = contentMode;
        this.shouldCache = z15;
        this.showLoader = z16;
        this.onImageLoadSuccess = onImageLoadSuccess;
        this.onImageLoadError = onImageLoadError;
        this.alternate = alternate;
    }

    public /* synthetic */ EGDSTeamExternalButtonAttributes(boolean z14, AbstractC62205g abstractC62205g, Integer num, Integer num2, EnumC85124b enumC85124b, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, boolean z15, boolean z16, Function0 function0, Function0 function02, Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? new AbstractC62205g.FillMaximumSize(0.0f, 1, null) : abstractC62205g, (i14 & 4) != 0 ? null : num, (i14 & 8) != 0 ? null : num2, (i14 & 16) != 0 ? EnumC85124b.f350449m : enumC85124b, (i14 & 32) != 0 ? new EGDSImageRoundCorner(null, null, 3, null) : eGDSImageRoundCorner, (i14 & 64) != 0 ? EnumC62201c.f247587e : enumC62201c, (i14 & 128) != 0 ? true : z15, (i14 & 256) == 0 ? z16 : true, (i14 & 512) != 0 ? a.f350466d : function0, (i14 & 1024) != 0 ? b.f350467d : function02, (i14 & 2048) != 0 ? C85123a.f350438a.m267639a() : function2);
    }
}
