package p204e9;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p173d9.InterfaceC21377e;

/* compiled from: AndroidSqliteDriver.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Le9/e;", "Ld9/e;", "", "execute", "()J", "R", "Lkotlin/Function1;", "Ld9/c;", "Ld9/b;", "mapper", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "close", "()V", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e9.e */
/* loaded from: classes12.dex */
public interface InterfaceC24338e extends InterfaceC21377e {
    /* renamed from: b */
    <R> R mo71923b(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper);

    void close();

    long execute();
}
