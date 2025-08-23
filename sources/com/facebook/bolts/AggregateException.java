package com.facebook.bolts;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AggregateException.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u0000 \u000f2\u00060\u0001j\u0002`\u0002:\u0001\u0010J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\tR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m122960d2 = {"Lcom/facebook/bolts/AggregateException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Ljava/io/PrintStream;", "err", "", "printStackTrace", "(Ljava/io/PrintStream;)V", "Ljava/io/PrintWriter;", "(Ljava/io/PrintWriter;)V", "", "", "d", "Ljava/util/List;", "innerThrowables", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-bolts_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class AggregateException extends Exception {
    private static final long serialVersionUID = 1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Throwable> innerThrowables;

    @Override // java.lang.Throwable
    public void printStackTrace(@NotNull PrintStream err) {
        Intrinsics.checkNotNullParameter(err, "err");
        super.printStackTrace(err);
        int i14 = -1;
        for (Throwable th4 : this.innerThrowables) {
            err.append("\n");
            err.append("  Inner throwable #");
            i14++;
            err.append((CharSequence) String.valueOf(i14));
            err.append(": ");
            if (th4 != null) {
                th4.printStackTrace(err);
            }
            err.append("\n");
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(@NotNull PrintWriter err) {
        Intrinsics.checkNotNullParameter(err, "err");
        super.printStackTrace(err);
        int i14 = -1;
        for (Throwable th4 : this.innerThrowables) {
            err.append("\n");
            err.append("  Inner throwable #");
            i14++;
            err.append((CharSequence) String.valueOf(i14));
            err.append(": ");
            if (th4 != null) {
                th4.printStackTrace(err);
            }
            err.append("\n");
        }
    }
}
