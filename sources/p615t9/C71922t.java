package p615t9;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gu3.C30752e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p314i9.InterfaceC33914a;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lt9/t;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Li9/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Li9/a;", "b", "Li9/a;", "instance", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t9.t */
/* loaded from: classes12.dex */
public final class C71922t {

    /* renamed from: a */
    @NotNull
    public static final C71922t f288334a = new C71922t();

    /* renamed from: b, reason: from kotlin metadata */
    public static InterfaceC33914a instance;

    @NotNull
    /* renamed from: a */
    public final synchronized InterfaceC33914a m224497a(@NotNull Context context) {
        InterfaceC33914a interfaceC33914aM100810a;
        interfaceC33914aM100810a = instance;
        if (interfaceC33914aM100810a == null) {
            interfaceC33914aM100810a = new InterfaceC33914a.a().m100811b(C30752e.m91807s(C71915m.m224471m(context), "image_cache")).m100810a();
            instance = interfaceC33914aM100810a;
        }
        return interfaceC33914aM100810a;
    }
}
