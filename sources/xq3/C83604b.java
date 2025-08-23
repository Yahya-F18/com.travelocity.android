package xq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatagramFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lxq3/b;", "Lxq3/a;", "<init>", "()V", "Ljava/net/DatagramSocket;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/net/DatagramSocket;", "", "buffer", "Ljava/net/DatagramPacket;", "b", "([B)Ljava/net/DatagramPacket;", "Ljava/net/InetAddress;", PlaceTypes.ADDRESS, "", "port", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([BLjava/net/InetAddress;I)Ljava/net/DatagramPacket;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: xq3.b */
/* loaded from: classes11.dex */
public final class C83604b implements InterfaceC83603a {
    @Override // xq3.InterfaceC83603a
    @NotNull
    /* renamed from: a */
    public DatagramSocket mo263528a() throws SocketException {
        return new DatagramSocket();
    }

    @Override // xq3.InterfaceC83603a
    @NotNull
    /* renamed from: b */
    public DatagramPacket mo263529b(@NotNull byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return new DatagramPacket(buffer, buffer.length);
    }

    @Override // xq3.InterfaceC83603a
    @NotNull
    /* renamed from: c */
    public DatagramPacket mo263530c(@NotNull byte[] buffer, @NotNull InetAddress address, int port) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(address, "address");
        return new DatagramPacket(buffer, buffer.length, address, port);
    }
}
