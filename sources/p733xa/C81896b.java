package p733xa;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21378f;
import p770ya.InterfaceC85131a;

/* compiled from: factoryHelpers.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ld9/d;", "driver", "Lxa/f;", "b", "(Ld9/d;)Lxa/f;", "Ld9/f;", "Ld9/b$b;", "", "d", "()Ld9/f;", "apollo-normalized-cache-sqlite_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xa.b */
/* loaded from: classes12.dex */
public final class C81896b {
    @NotNull
    /* renamed from: b */
    public static final InterfaceC81900f m259359b(@NotNull InterfaceC21376d driver) {
        InterfaceC21376d interfaceC21376d;
        Intrinsics.checkNotNullParameter(driver, "driver");
        C81897c.m259362a(driver, m259361d());
        final ArrayList arrayList = new ArrayList();
        try {
            interfaceC21376d = driver;
        } catch (Exception e14) {
            e = e14;
            interfaceC21376d = driver;
        }
        try {
            InterfaceC21376d.a.m62754b(interfaceC21376d, null, "SELECT name FROM sqlite_master WHERE type='table' ORDER BY name;", new Function1() { // from class: xa.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C81896b.m259360c(arrayList, (InterfaceC21375c) obj);
                }
            }, 0, null, 16, null);
        } catch (Exception e15) {
            e = e15;
            kotlin.Function1.m1231c().invoke(new Exception("An exception occurred while looking up the table names", e));
            if (arrayList.isEmpty()) {
            }
            return new C81899e(InterfaceC85131a.INSTANCE.m267661b(interfaceC21376d).getJsonQueries());
        }
        if (!arrayList.isEmpty() || arrayList.contains("records")) {
            return new C81899e(InterfaceC85131a.INSTANCE.m267661b(interfaceC21376d).getJsonQueries());
        }
        throw new IllegalStateException(("Apollo: Cannot find the 'records' table? (found '" + arrayList + "' instead)").toString());
    }

    /* renamed from: c */
    public static final InterfaceC21374b m259360c(List list, InterfaceC21375c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        while (cursor.next().getValue().booleanValue()) {
            String string = cursor.getString(0);
            if (string == null) {
                string = "";
            }
            list.add(string);
        }
        return InterfaceC21374b.b.m62742a(InterfaceC21374b.INSTANCE.m62741a());
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC21378f<InterfaceC21374b.b<Unit>> m259361d() {
        return InterfaceC85131a.INSTANCE.m267660a();
    }
}
