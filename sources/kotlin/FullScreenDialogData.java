package kotlin;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullscreenDialog.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0084\u0001\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b/\u00104R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b#\u00105\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b6\u0010\u0018¨\u00067"}, m122960d2 = {"Lcq1/v;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lnd3/t;", "toolbarNavIcon", "Lnd3/x;", "toolbarType", "", "Lnd3/e;", "toolbarActions", "Lkotlin/Function0;", "", "onDismiss", "dialogContent", "", "backgroundColor", "toolbarNavIconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnd3/t;Lnd3/x;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ILjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lnd3/t;Lnd3/x;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ILjava/lang/String;)Lcq1/v;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "h", "Lnd3/t;", "k", "()Lnd3/t;", "d", "Lnd3/x;", "m", "()Lnd3/x;", "e", "Ljava/util/List;", "j", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "I", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cq1.v, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class FullScreenDialogData {

    /* renamed from: j */
    public static final int f70451j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC54971t toolbarNavIcon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC54975x toolbarType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSToolBarActionItem> toolbarActions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onDismiss;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> dialogContent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int backgroundColor;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String toolbarNavIconContentDescription;

    public FullScreenDialogData() {
        this(null, null, null, null, null, null, null, 0, null, 511, null);
    }

    /* renamed from: b */
    public static final Unit m59803b() {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static /* synthetic */ FullScreenDialogData m59804d(FullScreenDialogData fullScreenDialogData, String str, String str2, EnumC54971t enumC54971t, EnumC54975x enumC54975x, List list, Function0 function0, Function2 function2, int i14, String str3, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = fullScreenDialogData.title;
        }
        if ((i15 & 2) != 0) {
            str2 = fullScreenDialogData.subtitle;
        }
        if ((i15 & 4) != 0) {
            enumC54971t = fullScreenDialogData.toolbarNavIcon;
        }
        if ((i15 & 8) != 0) {
            enumC54975x = fullScreenDialogData.toolbarType;
        }
        if ((i15 & 16) != 0) {
            list = fullScreenDialogData.toolbarActions;
        }
        if ((i15 & 32) != 0) {
            function0 = fullScreenDialogData.onDismiss;
        }
        if ((i15 & 64) != 0) {
            function2 = fullScreenDialogData.dialogContent;
        }
        if ((i15 & 128) != 0) {
            i14 = fullScreenDialogData.backgroundColor;
        }
        if ((i15 & 256) != 0) {
            str3 = fullScreenDialogData.toolbarNavIconContentDescription;
        }
        int i16 = i14;
        String str4 = str3;
        Function0 function02 = function0;
        Function2 function22 = function2;
        List list2 = list;
        EnumC54971t enumC54971t2 = enumC54971t;
        return fullScreenDialogData.m59805c(str, str2, enumC54971t2, enumC54975x, list2, function02, function22, i16, str4);
    }

    @NotNull
    /* renamed from: c */
    public final FullScreenDialogData m59805c(String title, String subtitle, @NotNull EnumC54971t toolbarNavIcon, EnumC54975x toolbarType, @NotNull List<EGDSToolBarActionItem> toolbarActions, @NotNull Function0<Unit> onDismiss, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> dialogContent, int backgroundColor, String toolbarNavIconContentDescription) {
        Intrinsics.checkNotNullParameter(toolbarNavIcon, "toolbarNavIcon");
        Intrinsics.checkNotNullParameter(toolbarActions, "toolbarActions");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        return new FullScreenDialogData(title, subtitle, toolbarNavIcon, toolbarType, toolbarActions, onDismiss, dialogContent, backgroundColor, toolbarNavIconContentDescription);
    }

    /* renamed from: e, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullScreenDialogData)) {
            return false;
        }
        FullScreenDialogData fullScreenDialogData = (FullScreenDialogData) other;
        return Intrinsics.m123810e(this.title, fullScreenDialogData.title) && Intrinsics.m123810e(this.subtitle, fullScreenDialogData.subtitle) && this.toolbarNavIcon == fullScreenDialogData.toolbarNavIcon && this.toolbarType == fullScreenDialogData.toolbarType && Intrinsics.m123810e(this.toolbarActions, fullScreenDialogData.toolbarActions) && Intrinsics.m123810e(this.onDismiss, fullScreenDialogData.onDismiss) && Intrinsics.m123810e(this.dialogContent, fullScreenDialogData.dialogContent) && this.backgroundColor == fullScreenDialogData.backgroundColor && Intrinsics.m123810e(this.toolbarNavIconContentDescription, fullScreenDialogData.toolbarNavIconContentDescription);
    }

    @NotNull
    /* renamed from: f */
    public final Function2<InterfaceC3048a, Integer, Unit> m59807f() {
        return this.dialogContent;
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m59808g() {
        return this.onDismiss;
    }

    /* renamed from: h, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.toolbarNavIcon.hashCode()) * 31;
        EnumC54975x enumC54975x = this.toolbarType;
        int iHashCode3 = (((((((((iHashCode2 + (enumC54975x == null ? 0 : enumC54975x.hashCode())) * 31) + this.toolbarActions.hashCode()) * 31) + this.onDismiss.hashCode()) * 31) + this.dialogContent.hashCode()) * 31) + Integer.hashCode(this.backgroundColor)) * 31;
        String str3 = this.toolbarNavIconContentDescription;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: j */
    public final List<EGDSToolBarActionItem> m59811j() {
        return this.toolbarActions;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final EnumC54971t getToolbarNavIcon() {
        return this.toolbarNavIcon;
    }

    /* renamed from: l, reason: from getter */
    public final String getToolbarNavIconContentDescription() {
        return this.toolbarNavIconContentDescription;
    }

    /* renamed from: m, reason: from getter */
    public final EnumC54975x getToolbarType() {
        return this.toolbarType;
    }

    @NotNull
    public String toString() {
        return "FullScreenDialogData(title=" + this.title + ", subtitle=" + this.subtitle + ", toolbarNavIcon=" + this.toolbarNavIcon + ", toolbarType=" + this.toolbarType + ", toolbarActions=" + this.toolbarActions + ", onDismiss=" + this.onDismiss + ", dialogContent=" + this.dialogContent + ", backgroundColor=" + this.backgroundColor + ", toolbarNavIconContentDescription=" + this.toolbarNavIconContentDescription + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FullScreenDialogData(String str, String str2, @NotNull EnumC54971t toolbarNavIcon, EnumC54975x enumC54975x, @NotNull List<EGDSToolBarActionItem> toolbarActions, @NotNull Function0<Unit> onDismiss, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> dialogContent, int i14, String str3) {
        Intrinsics.checkNotNullParameter(toolbarNavIcon, "toolbarNavIcon");
        Intrinsics.checkNotNullParameter(toolbarActions, "toolbarActions");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        this.title = str;
        this.subtitle = str2;
        this.toolbarNavIcon = toolbarNavIcon;
        this.toolbarType = enumC54975x;
        this.toolbarActions = toolbarActions;
        this.onDismiss = onDismiss;
        this.dialogContent = dialogContent;
        this.backgroundColor = i14;
        this.toolbarNavIconContentDescription = str3;
    }

    public /* synthetic */ FullScreenDialogData(String str, String str2, EnumC54971t enumC54971t, EnumC54975x enumC54975x, List list, Function0 function0, Function2 function2, int i14, String str3, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, (i15 & 2) != 0 ? null : str2, (i15 & 4) != 0 ? EnumC54971t.f217476f : enumC54971t, (i15 & 8) != 0 ? EnumC54975x.f217496e : enumC54975x, (i15 & 16) != 0 ? C41063f.m123527n() : list, (i15 & 32) != 0 ? new Function0() { // from class: cq1.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FullScreenDialogData.m59803b();
            }
        } : function0, (i15 & 64) != 0 ? C20496q.f70428a.m59782a() : function2, (i15 & 128) != 0 ? C18515R.color.dialog__full_screen__default__background_color : i14, (i15 & 256) != 0 ? null : str3);
    }
}
