package mu1;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import lt1.C45278k;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60961d;

/* compiled from: ValidatableField.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\b!\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R+\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lmu1/g;", "Lmu1/e;", "Ln0/i1;", "", "errorMessage", "<init>", "(Ln0/i1;)V", "", Defaults.ABLY_VERSION_PARAM, "()Z", "validate", "u", "()Ljava/lang/String;", GrowthMobileProviderImpl.MESSAGE, "", "y", "(Ljava/lang/String;)V", "s", "()V", "w", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "<set-?>", "b", "h", "z", "(Z)V", "valid", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mu1.g */
/* loaded from: classes18.dex */
public abstract class AbstractC53213g implements InterfaceC53211e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 valid;

    public AbstractC53213g(@NotNull InterfaceC53449i1<String> errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.valid = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: x */
    public static final boolean m166935x(AbstractC53213g abstractC53213g) {
        return abstractC53213g.mo114285v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ku1.InterfaceC42181e
    /* renamed from: h */
    public boolean mo132874h() {
        return ((Boolean) this.valid.getValue()).booleanValue();
    }

    /* renamed from: s */
    public void m166936s() {
        this.errorMessage.setValue(C45278k.m142997a(StringCompanionObject.f160334a));
    }

    /* renamed from: t */
    public final boolean m166937t() {
        InterfaceC60961d interfaceC60961dMo114283a = getFieldValidationHandler();
        if (interfaceC60961dMo114283a == null) {
            return true;
        }
        boolean zMo190397c = interfaceC60961dMo114283a.mo190397c(this.errorMessage.getValue());
        m166939z(zMo190397c);
        return zMo190397c;
    }

    /* renamed from: u */
    public String mo114300u() {
        InterfaceC60961d interfaceC60961dMo114283a;
        if (!mo114285v() || (interfaceC60961dMo114283a = getFieldValidationHandler()) == null) {
            return null;
        }
        return interfaceC60961dMo114283a.mo190400f(C45278k.m142997a(StringCompanionObject.f160334a));
    }

    /* renamed from: v */
    public abstract boolean mo114285v();

    @Override // ku1.InterfaceC42181e
    public boolean validate() {
        String strM142997a;
        if (m166938w()) {
            strM142997a = mo114300u();
            if (strM142997a == null) {
                strM142997a = "";
            }
        } else {
            strM142997a = C45278k.m142997a(StringCompanionObject.f160334a);
        }
        mo114312y(strM142997a);
        return m166937t();
    }

    /* renamed from: w */
    public final boolean m166938w() {
        InterfaceC60961d interfaceC60961dMo114283a = getFieldValidationHandler();
        if (interfaceC60961dMo114283a != null) {
            return interfaceC60961dMo114283a.mo190398d(new Function0() { // from class: mu1.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(AbstractC53213g.m166935x(this.f213393d));
                }
            });
        }
        return false;
    }

    /* renamed from: y */
    public void mo114312y(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.errorMessage.setValue(message);
    }

    /* renamed from: z */
    public void m166939z(boolean z14) {
        this.valid.setValue(Boolean.valueOf(z14));
    }
}
