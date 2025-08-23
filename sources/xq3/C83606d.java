package xq3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DnsResolver.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lxq3/d;", "Lxq3/c;", "<init>", "()V", "", "host", "Ljava/net/InetAddress;", "resolve", "(Ljava/lang/String;)Ljava/net/InetAddress;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: xq3.d */
/* loaded from: classes11.dex */
public final class C83606d implements InterfaceC83605c {
    @Override // xq3.InterfaceC83605c
    @NotNull
    public InetAddress resolve(@NotNull String host) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(host, "host");
        InetAddress byName = InetAddress.getByName(host);
        Intrinsics.checkNotNullExpressionValue(byName, "InetAddress.getByName(host)");
        return byName;
    }
}
