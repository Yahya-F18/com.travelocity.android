package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"okio/Okio__JvmOkioKt", "okio/Okio__OkioKt", "okio/Okio__ZlibOkioKt"}, m122961k = 4, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class zzbpb {
    @NotNull
    public static final zzbpj zza(@NotNull Socket socket) throws IOException {
        int i14 = zzbpc.zza;
        Intrinsics.checkNotNullParameter(socket, "<this>");
        zzbpk zzbpkVar = new zzbpk(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        sink sink = new sink(outputStream, zzbpkVar);
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new zzbos(zzbpkVar, sink);
    }

    @NotNull
    public static final zzbpl zzb(@NotNull Socket socket) throws IOException {
        int i14 = zzbpc.zza;
        Intrinsics.checkNotNullParameter(socket, "<this>");
        zzbpk zzbpkVar = new zzbpk(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        source source = new source(inputStream, zzbpkVar);
        Intrinsics.checkNotNullParameter(source, "source");
        return new zzbot(zzbpkVar, source);
    }

    @NotNull
    public static final zzbox zzc(@NotNull zzbpl zzbplVar) {
        Intrinsics.checkNotNullParameter(zzbplVar, "<this>");
        return new buffer(zzbplVar);
    }

    @NotNull
    public static final zzbow zzd(@NotNull zzbpj zzbpjVar) {
        Intrinsics.checkNotNullParameter(zzbpjVar, "<this>");
        return new buffer(zzbpjVar);
    }
}
