package coil.compose;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;

/* compiled from: LocalImageLoader.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u001e\b\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00038GX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0004\u0092\u0001\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m122960d2 = {"Lcoil/compose/d;", "", "Ln0/u1;", "Lg9/e;", "delegate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/u1;)Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/u1;Landroidx/compose/runtime/a;I)Lg9/e;", "getCurrent$annotations", "()V", "current", "coil-compose-singleton_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
@JvmInline
@SourceDebugExtension
/* renamed from: coil.compose.d */
/* loaded from: classes12.dex */
public final class C8505d {

    /* compiled from: LocalImageLoader.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lg9/e;", "g", "()Lg9/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.d$a */
    public static final class a extends Lambda implements Function0<InterfaceC29139e> {

        /* renamed from: d */
        public static final a f43316d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC29139e invoke() {
            return null;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC53500u1 m34576b(AbstractC53500u1 abstractC53500u1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            abstractC53500u1 = C53482q.m167590f(a.f43316d);
        }
        return m34575a(abstractC53500u1);
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public static final InterfaceC29139e m34577c(AbstractC53500u1<InterfaceC29139e> abstractC53500u1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-617597678, i14, -1, "coil.compose.ImageLoaderProvidableCompositionLocal.<get-current> (LocalImageLoader.kt:49)");
        }
        InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048a.mo12231e(abstractC53500u1);
        if (interfaceC29139eM86713a == null) {
            interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC29139eM86713a;
    }

    @NotNull
    /* renamed from: a */
    public static AbstractC53500u1<InterfaceC29139e> m34575a(@NotNull AbstractC53500u1<InterfaceC29139e> abstractC53500u1) {
        return abstractC53500u1;
    }
}
