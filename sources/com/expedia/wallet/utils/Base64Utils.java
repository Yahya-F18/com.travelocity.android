package com.expedia.wallet.utils;

import android.util.Base64;
import com.expedia.wallet.domain.utils.Base64Encoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Base64Utils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/wallet/utils/Base64Utils;", "Lcom/expedia/wallet/domain/utils/Base64Encoder;", "<init>", "()V", "utf8", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "Ljava/nio/charset/Charset;", "encode", "Lkotlin/Result;", "", "input", "encode-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "decode", "decode-IoAF18A", "wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class Base64Utils implements Base64Encoder {
    private final Charset utf8 = StandardCharsets.UTF_8;

    @Override // com.expedia.wallet.domain.utils.Base64Encoder
    @NotNull
    /* renamed from: decode-IoAF18A */
    public Object mo280078decodeIoAF18A(String input) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (input == null || input.length() == 0) {
                throw new IllegalArgumentException("Cannot decode: input is null or empty.");
            }
            byte[] bArrDecode = Base64.decode(input, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            Charset utf8 = this.utf8;
            Intrinsics.checkNotNullExpressionValue(utf8, "utf8");
            return Result.m122974b(new String(bArrDecode, utf8));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m122974b(ResultKt.m122983a(th4));
        }
    }

    @Override // com.expedia.wallet.domain.utils.Base64Encoder
    @NotNull
    /* renamed from: encode-IoAF18A */
    public Object mo280079encodeIoAF18A(String input) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (input == null || input.length() == 0) {
                throw new IllegalArgumentException("Cannot encode: input is null or empty.");
            }
            Charset utf8 = this.utf8;
            Intrinsics.checkNotNullExpressionValue(utf8, "utf8");
            byte[] bytes = input.getBytes(utf8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Result.m122974b(Base64.encodeToString(bytes, 2));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m122974b(ResultKt.m122983a(th4));
        }
    }
}
