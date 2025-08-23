package p698wa;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p173d9.C21373a;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21378f;
import p204e9.C24337d;
import p616ta.AbstractC71950o;
import p616ta.AbstractC71951p;
import p733xa.C81896b;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;
import p802z7.C86901f;

/* compiled from: SqlNormalizedCacheFactory.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BU\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0004\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lwa/c;", "Lta/p;", "Ld9/d;", "driver", "<init>", "(Ld9/d;)V", "Landroid/content/Context;", "context", "", "name", "Ly7/h$c;", "factory", "Lkotlin/Function1;", "Ly7/g;", "", "configure", "", "useNoBackupDirectory", "", "windowSizeBytes", "(Landroid/content/Context;Ljava/lang/String;Ly7/h$c;Lkotlin/jvm/functions/Function1;ZLjava/lang/Long;)V", "Lta/o;", "b", "()Lta/o;", "Ld9/d;", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wa.c */
/* loaded from: classes12.dex */
public final class C79037c extends AbstractC71951p {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21376d driver;

    /* compiled from: SqlNormalizedCacheFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"wa/c$a", "Le9/d$a;", "Ly7/g;", "db", "", "b", "(Ly7/g;)V", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wa.c$a */
    public static final class a extends C24337d.a {

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC84911g, Unit> f324420e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super InterfaceC84911g, Unit> function1, InterfaceC21378f<InterfaceC21374b.b<Unit>> interfaceC21378f, C21373a[] c21373aArr) {
            super(interfaceC21378f, c21373aArr);
            this.f324420e = function1;
        }

        @Override // p767y7.InterfaceC84912h.a
        /* renamed from: b */
        public void mo22823b(InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            super.mo22823b(db4);
            Function1<InterfaceC84911g, Unit> function1 = this.f324420e;
            if (function1 != null) {
                function1.invoke(db4);
            }
        }
    }

    public C79037c(@NotNull InterfaceC21376d driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.driver = driver;
    }

    @Override // p616ta.AbstractC71951p
    @NotNull
    /* renamed from: b */
    public AbstractC71950o mo224558b() {
        return new C79036b(C81896b.m259359b(this.driver));
    }

    public /* synthetic */ C79037c(Context context, String str, InterfaceC84912h.c cVar, Function1 function1, boolean z14, Long l14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? "apollo.db" : str, (i14 & 4) != 0 ? new C86901f() : cVar, (i14 & 8) != 0 ? null : function1, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? null : l14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public C79037c(@NotNull Context context, String str, @NotNull InterfaceC84912h.c factory, Function1<? super InterfaceC84911g, Unit> function1, boolean z14, Long l14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(factory, "factory");
        InterfaceC21378f<InterfaceC21374b.b<Unit>> interfaceC21378fM259361d = C81896b.m259361d();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(new C24337d(interfaceC21378fM259361d, applicationContext, str, factory, new a(function1, C81896b.m259361d(), new C21373a[0]), 0, z14, l14, 32, null));
    }
}
