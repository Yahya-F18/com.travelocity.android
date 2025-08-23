package xq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatagramFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lxq3/a;", "", "Ljava/net/DatagramSocket;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/net/DatagramSocket;", "", "buffer", "Ljava/net/DatagramPacket;", "b", "([B)Ljava/net/DatagramPacket;", "Ljava/net/InetAddress;", PlaceTypes.ADDRESS, "", "port", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([BLjava/net/InetAddress;I)Ljava/net/DatagramPacket;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: xq3.a */
/* loaded from: classes11.dex */
public interface InterfaceC83603a {
    @NotNull
    /* renamed from: a */
    DatagramSocket mo263528a() throws SocketException;

    @NotNull
    /* renamed from: b */
    DatagramPacket mo263529b(@NotNull byte[] buffer);

    @NotNull
    /* renamed from: c */
    DatagramPacket mo263530c(@NotNull byte[] buffer, @NotNull InetAddress address, int port);
}
