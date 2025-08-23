package v13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o03.Validations;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;

/* compiled from: InputModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJD\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0013\u0010+\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010¨\u0006,"}, m122960d2 = {"Lv13/g;", "", "", "value", "", "isFocused", "Lw13/h;", "validationResult", "", "Lo03/ab;", "validationList", "<init>", "(Ljava/lang/String;ZLw13/h;Ljava/util/List;)V", "b", "(Ljava/lang/String;ZLw13/h;Ljava/util/List;)Lv13/g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "setValue", "(Ljava/lang/String;)V", "Z", "h", "()Z", "setFocused", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw13/h;", PhoneLaunchActivity.TAG, "()Lw13/h;", "setValidationResult", "(Lw13/h;)V", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "validationMessage", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v13.g, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class InputModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isFocused;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public AbstractC78679h validationResult;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Validations> validationList;

    public InputModel() {
        this(null, false, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ InputModel m241879c(InputModel inputModel, String str, boolean z14, AbstractC78679h abstractC78679h, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = inputModel.value;
        }
        if ((i14 & 2) != 0) {
            z14 = inputModel.isFocused;
        }
        if ((i14 & 4) != 0) {
            abstractC78679h = inputModel.validationResult;
        }
        if ((i14 & 8) != 0) {
            list = inputModel.validationList;
        }
        return inputModel.m241881b(str, z14, abstractC78679h, list);
    }

    /* renamed from: a */
    public final String m241880a() {
        AbstractC78679h abstractC78679h = this.validationResult;
        if (abstractC78679h == null || !(abstractC78679h instanceof AbstractC78679h.a)) {
            return null;
        }
        return ((AbstractC78679h.a) abstractC78679h).getErrorMessage();
    }

    @NotNull
    /* renamed from: b */
    public final InputModel m241881b(String value, boolean isFocused, AbstractC78679h validationResult, List<Validations> validationList) {
        return new InputModel(value, isFocused, validationResult, validationList);
    }

    /* renamed from: d */
    public final List<Validations> m241882d() {
        return this.validationList;
    }

    /* renamed from: e */
    public final String m241883e() {
        return m241880a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputModel)) {
            return false;
        }
        InputModel inputModel = (InputModel) other;
        return Intrinsics.m123810e(this.value, inputModel.value) && this.isFocused == inputModel.isFocused && Intrinsics.m123810e(this.validationResult, inputModel.validationResult) && Intrinsics.m123810e(this.validationList, inputModel.validationList);
    }

    /* renamed from: f, reason: from getter */
    public final AbstractC78679h getValidationResult() {
        return this.validationResult;
    }

    /* renamed from: g, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    public int hashCode() {
        String str = this.value;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isFocused)) * 31;
        AbstractC78679h abstractC78679h = this.validationResult;
        int iHashCode2 = (iHashCode + (abstractC78679h == null ? 0 : abstractC78679h.hashCode())) * 31;
        List<Validations> list = this.validationList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InputModel(value=" + this.value + ", isFocused=" + this.isFocused + ", validationResult=" + this.validationResult + ", validationList=" + this.validationList + ")";
    }

    public InputModel(String str, boolean z14, AbstractC78679h abstractC78679h, List<Validations> list) {
        this.value = str;
        this.isFocused = z14;
        this.validationResult = abstractC78679h;
        this.validationList = list;
    }

    public /* synthetic */ InputModel(String str, boolean z14, AbstractC78679h abstractC78679h, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : abstractC78679h, (i14 & 8) != 0 ? null : list);
    }
}
