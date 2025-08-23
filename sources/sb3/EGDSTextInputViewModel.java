package sb3;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTextInputViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010&R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010&R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b\"\u0010\u001a\"\u0004\b*\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b)\u0010-\"\u0004\b.\u0010/R\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010#\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010&R*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b*\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006O"}, m122960d2 = {"Lsb3/q;", "Lsb3/i;", "", PillElement.JSON_PROPERTY_LABEL, "value", "placeholder", "", "isEditable", "errorMessage", "Landroid/graphics/drawable/Drawable;", "leftDrawable", "rightDrawable", "Lsb3/p;", "textInputType", "instructions", "", "Lsb3/t;", "selectOptions", "Lkotlin/Function1;", "", "onOptionSelected", "Landroid/view/View$OnClickListener;", "clickListener", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lsb3/p;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroid/view/View$OnClickListener;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "(Ljava/lang/String;)V", "e", "p", PhoneLaunchActivity.TAG, "n", "g", "Z", "()Z", "j", "(Z)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "l", "i", "Landroid/graphics/drawable/Drawable;", "s", "()Landroid/graphics/drawable/Drawable;", "setLeftDrawable", "(Landroid/graphics/drawable/Drawable;)V", "u", "setRightDrawable", "k", "Lsb3/p;", "w", "()Lsb3/p;", "setTextInputType", "(Lsb3/p;)V", "r", "setInstructions", "Ljava/util/List;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/List;", "x", "(Ljava/util/List;)V", "Lkotlin/jvm/functions/Function1;", "t", "()Lkotlin/jvm/functions/Function1;", "o", "Landroid/view/View$OnClickListener;", "q", "()Landroid/view/View$OnClickListener;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.q, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTextInputViewModel extends AbstractC68184i {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String value;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public String placeholder;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean isEditable;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public String errorMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public Drawable leftDrawable;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public Drawable rightDrawable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public EnumC68191p textInputType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public String instructions;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public List<Option> selectOptions;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Option, Unit> onOptionSelected;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final View.OnClickListener clickListener;

    /* compiled from: EGDSTextInputViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lsb3/t;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsb3/t;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: sb3.q$a */
    public static final class a extends Lambda implements Function1<Option, Unit> {

        /* renamed from: d */
        public static final a f272841d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m213992a(@NotNull Option it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Option option) {
            m213992a(option);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ EGDSTextInputViewModel(String str, String str2, String str3, boolean z14, String str4, Drawable drawable, Drawable drawable2, EnumC68191p enumC68191p, String str5, List list, Function1 function1, View.OnClickListener onClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? "" : str4, (i14 & 32) != 0 ? null : drawable, (i14 & 64) != 0 ? null : drawable2, (i14 & 128) != 0 ? EnumC68191p.f272817e : enumC68191p, (i14 & 256) != 0 ? null : str5, (i14 & 512) != 0 ? null : list, (i14 & 1024) != 0 ? a.f272841d : function1, (i14 & 2048) != 0 ? null : onClickListener);
    }

    @Override // sb3.AbstractC68184i
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // sb3.AbstractC68184i
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getLabel() {
        return this.label;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: d, reason: from getter */
    public String getPlaceholder() {
        return this.placeholder;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: e, reason: from getter */
    public String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTextInputViewModel)) {
            return false;
        }
        EGDSTextInputViewModel eGDSTextInputViewModel = (EGDSTextInputViewModel) other;
        return Intrinsics.m123810e(this.label, eGDSTextInputViewModel.label) && Intrinsics.m123810e(this.value, eGDSTextInputViewModel.value) && Intrinsics.m123810e(this.placeholder, eGDSTextInputViewModel.placeholder) && this.isEditable == eGDSTextInputViewModel.isEditable && Intrinsics.m123810e(this.errorMessage, eGDSTextInputViewModel.errorMessage) && Intrinsics.m123810e(this.leftDrawable, eGDSTextInputViewModel.leftDrawable) && Intrinsics.m123810e(this.rightDrawable, eGDSTextInputViewModel.rightDrawable) && this.textInputType == eGDSTextInputViewModel.textInputType && Intrinsics.m123810e(this.instructions, eGDSTextInputViewModel.instructions) && Intrinsics.m123810e(this.selectOptions, eGDSTextInputViewModel.selectOptions) && Intrinsics.m123810e(this.onOptionSelected, eGDSTextInputViewModel.onOptionSelected) && Intrinsics.m123810e(this.clickListener, eGDSTextInputViewModel.clickListener);
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: f, reason: from getter */
    public boolean getIsEditable() {
        return this.isEditable;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholder;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isEditable)) * 31) + this.errorMessage.hashCode()) * 31;
        Drawable drawable = this.leftDrawable;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.rightDrawable;
        int iHashCode5 = (((iHashCode4 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31) + this.textInputType.hashCode()) * 31;
        String str3 = this.instructions;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Option> list = this.selectOptions;
        int iHashCode7 = (((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.onOptionSelected.hashCode()) * 31;
        View.OnClickListener onClickListener = this.clickListener;
        return iHashCode7 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: j */
    public void mo213941j(boolean z14) {
        this.isEditable = z14;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: l */
    public void mo213943l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: m */
    public void mo213944m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.label = str;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: n */
    public void mo213945n(String str) {
        this.placeholder = str;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: p */
    public void mo213947p(String str) {
        this.value = str;
    }

    /* renamed from: q, reason: from getter */
    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    /* renamed from: r, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* renamed from: s, reason: from getter */
    public final Drawable getLeftDrawable() {
        return this.leftDrawable;
    }

    @NotNull
    /* renamed from: t */
    public final Function1<Option, Unit> m213987t() {
        return this.onOptionSelected;
    }

    @NotNull
    public String toString() {
        return "EGDSTextInputViewModel(label=" + this.label + ", value=" + this.value + ", placeholder=" + this.placeholder + ", isEditable=" + this.isEditable + ", errorMessage=" + this.errorMessage + ", leftDrawable=" + this.leftDrawable + ", rightDrawable=" + this.rightDrawable + ", textInputType=" + this.textInputType + ", instructions=" + this.instructions + ", selectOptions=" + this.selectOptions + ", onOptionSelected=" + this.onOptionSelected + ", clickListener=" + this.clickListener + ")";
    }

    /* renamed from: u, reason: from getter */
    public final Drawable getRightDrawable() {
        return this.rightDrawable;
    }

    /* renamed from: v */
    public final List<Option> m213989v() {
        return this.selectOptions;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final EnumC68191p getTextInputType() {
        return this.textInputType;
    }

    /* renamed from: x */
    public final void m213991x(List<Option> list) {
        this.selectOptions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTextInputViewModel(@NotNull String label, String str, String str2, boolean z14, @NotNull String errorMessage, Drawable drawable, Drawable drawable2, @NotNull EnumC68191p textInputType, String str3, List<Option> list, @NotNull Function1<? super Option, Unit> onOptionSelected, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(textInputType, "textInputType");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        this.label = label;
        this.value = str;
        this.placeholder = str2;
        this.isEditable = z14;
        this.errorMessage = errorMessage;
        this.leftDrawable = drawable;
        this.rightDrawable = drawable2;
        this.textInputType = textInputType;
        this.instructions = str3;
        this.selectOptions = list;
        this.onOptionSelected = onOptionSelected;
        this.clickListener = onClickListener;
    }
}
