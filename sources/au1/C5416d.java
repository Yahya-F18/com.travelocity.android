package au1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import lt1.C45278k;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormValidation.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lau1/d;", "Lau1/a;", "<init>", "()V", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "getErrorMessage", "errorMessage", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: au1.d */
/* loaded from: classes18.dex */
public final /* data */ class C5416d implements InterfaceC5413a {

    /* renamed from: a */
    @NotNull
    public static final C5416d f29220a = new C5416d();

    @Override // au1.InterfaceC5413a
    @NotNull
    /* renamed from: a */
    public String mo25133a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return getErrorMessage();
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof C5416d);
    }

    @Override // au1.InterfaceC5413a
    @NotNull
    public String getErrorMessage() {
        return C45278k.m142997a(StringCompanionObject.f160334a);
    }

    public int hashCode() {
        return -1208607190;
    }

    @NotNull
    public String toString() {
        return "NoValidation";
    }
}
