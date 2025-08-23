package p369k3;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.NonNull;

/* compiled from: HtmlCompat.java */
@SuppressLint({"InlinedApi"})
/* renamed from: k3.b */
/* loaded from: classes.dex */
public final class C38633b {

    /* compiled from: HtmlCompat.java */
    /* renamed from: k3.b$a */
    public static class a {
        /* renamed from: a */
        public static Spanned m115538a(String str, int i14) {
            return Html.fromHtml(str, i14);
        }

        /* renamed from: b */
        public static Spanned m115539b(String str, int i14, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i14, imageGetter, tagHandler);
        }

        /* renamed from: c */
        public static String m115540c(Spanned spanned, int i14) {
            return Html.toHtml(spanned, i14);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Spanned m115537a(@NonNull String str, int i14) {
        return a.m115538a(str, i14);
    }
}
