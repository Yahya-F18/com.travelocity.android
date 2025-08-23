package pt1;

import au1.InterfaceC5413a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60961d;

/* compiled from: FieldValidationHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lpt1/c;", "Lpt1/d;", "", "Lau1/a;", "validations", "<init>", "(Ljava/util/List;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "e", "()Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pt1.c */
/* loaded from: classes18.dex */
public final class C60960c implements InterfaceC60961d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC5413a> validations;

    /* JADX WARN: Multi-variable type inference failed */
    public C60960c(@NotNull List<? extends InterfaceC5413a> validations) {
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.validations = validations;
    }

    @Override // pt1.InterfaceC60961d
    /* renamed from: a */
    public boolean mo190395a() {
        return InterfaceC60961d.a.m190402b(this);
    }

    @Override // pt1.InterfaceC60961d
    /* renamed from: b */
    public boolean mo190396b() {
        return InterfaceC60961d.a.m190403c(this);
    }

    @Override // pt1.InterfaceC60961d
    /* renamed from: c */
    public boolean mo190397c(@NotNull String str) {
        return InterfaceC60961d.a.m190401a(this, str);
    }

    @Override // pt1.InterfaceC60961d
    /* renamed from: d */
    public boolean mo190398d(@NotNull Function0<Boolean> function0) {
        return InterfaceC60961d.a.m190404d(this, function0);
    }

    @Override // pt1.InterfaceC60961d
    @NotNull
    /* renamed from: e */
    public List<InterfaceC5413a> mo190399e() {
        return this.validations;
    }

    @Override // pt1.InterfaceC60961d
    /* renamed from: f */
    public String mo190400f(@NotNull String text) {
        Object next;
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator<T> it = mo190399e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC5413a) next).mo25133a(text).length() > 0) {
                break;
            }
        }
        InterfaceC5413a interfaceC5413a = (InterfaceC5413a) next;
        if (interfaceC5413a != null) {
            return interfaceC5413a.getErrorMessage();
        }
        return null;
    }
}
