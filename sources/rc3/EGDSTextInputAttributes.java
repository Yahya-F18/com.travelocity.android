package rc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68191p;

/* compiled from: EGDSTextInputAttributes.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lrc3/b;", "", "", PillElement.JSON_PROPERTY_LABEL, "placeholder", "inputValue", "Lkotlin/Function1;", "", "onValueChange", "Lsb3/p;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lsb3/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "Lsb3/p;", "getType", "()Lsb3/p;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: rc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTextInputAttributes {

    /* renamed from: f */
    public static final int f255413f = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeholder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<String, Unit> onValueChange;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68191p type;

    /* compiled from: EGDSTextInputAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rc3.b$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final a f255419d = new a();

        public a() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTextInputAttributes(@NotNull String label, @NotNull String placeholder, @NotNull String inputValue, @NotNull Function1<? super String, Unit> onValueChange, @NotNull EnumC68191p type) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(type, "type");
        this.label = label;
        this.placeholder = placeholder;
        this.inputValue = inputValue;
        this.onValueChange = onValueChange;
        this.type = type;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getInputValue() {
        return this.inputValue;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c */
    public final Function1<String, Unit> m199189c() {
        return this.onValueChange;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTextInputAttributes)) {
            return false;
        }
        EGDSTextInputAttributes eGDSTextInputAttributes = (EGDSTextInputAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSTextInputAttributes.label) && Intrinsics.m123810e(this.placeholder, eGDSTextInputAttributes.placeholder) && Intrinsics.m123810e(this.inputValue, eGDSTextInputAttributes.inputValue) && Intrinsics.m123810e(this.onValueChange, eGDSTextInputAttributes.onValueChange) && this.type == eGDSTextInputAttributes.type;
    }

    public int hashCode() {
        return (((((((this.label.hashCode() * 31) + this.placeholder.hashCode()) * 31) + this.inputValue.hashCode()) * 31) + this.onValueChange.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTextInputAttributes(label=" + this.label + ", placeholder=" + this.placeholder + ", inputValue=" + this.inputValue + ", onValueChange=" + this.onValueChange + ", type=" + this.type + ")";
    }

    public /* synthetic */ EGDSTextInputAttributes(String str, String str2, String str3, Function1 function1, EnumC68191p enumC68191p, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? a.f255419d : function1, (i14 & 16) != 0 ? EnumC68191p.f272817e : enumC68191p);
    }
}
