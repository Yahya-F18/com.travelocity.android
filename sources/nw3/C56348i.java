package nw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63336f;
import rw3.AbstractC66193b;
import rw3.C66198c;

/* compiled from: PolymorphicSerializer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", "T", "Lrw3/b;", "Lqw3/c;", "decoder", "", "klassName", "Lnw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrw3/b;Lqw3/c;Ljava/lang/String;)Lnw3/c;", "Lqw3/f;", "encoder", "value", "Lnw3/q;", "b", "(Lrw3/b;Lqw3/f;Ljava/lang/Object;)Lnw3/q;", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nw3.i */
/* loaded from: classes11.dex */
public final class C56348i {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC56341c<T> m175555a(@NotNull AbstractC66193b<T> abstractC66193b, @NotNull InterfaceC63333c decoder, String str) {
        Intrinsics.checkNotNullParameter(abstractC66193b, "<this>");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC56341c<T> interfaceC56341cMo175563c = abstractC66193b.mo175563c(decoder, str);
        if (interfaceC56341cMo175563c != null) {
            return interfaceC56341cMo175563c;
        }
        C66198c.m207644a(str, abstractC66193b.mo175554e());
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC56356q<T> m175556b(@NotNull AbstractC66193b<T> abstractC66193b, @NotNull InterfaceC63336f encoder, @NotNull T value) {
        Intrinsics.checkNotNullParameter(abstractC66193b, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC56356q<T> interfaceC56356qMo175564d = abstractC66193b.mo175564d(encoder, value);
        if (interfaceC56356qMo175564d != null) {
            return interfaceC56356qMo175564d;
        }
        C66198c.m207645b(Reflection.m123839c(value.getClass()), abstractC66193b.mo175554e());
        throw new KotlinNothingValueException();
    }
}
