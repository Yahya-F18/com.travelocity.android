package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.handwriting.C2393f;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p166d2.C21185x;
import p166d2.C21187y;
import p166d2.ImeOptions;
import p562r3.C63605a;
import p724x1.C81433t0;

/* compiled from: EditorInfo.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a@\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Landroid/view/inputmethod/EditorInfo;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/t0;", "selection", "Ld2/s;", "imeOptions", "", "", "contentMimeTypes", "", "b", "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLd2/s;[Ljava/lang/String;)V", "", "bits", "flag", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.v0 */
/* loaded from: classes.dex */
public final class C2547v0 {
    /* renamed from: a */
    public static final boolean m9755a(int i14, int i15) {
        return (i14 & i15) == i15;
    }

    /* renamed from: b */
    public static final void m9756b(@NotNull EditorInfo editorInfo, @NotNull CharSequence charSequence, long j14, @NotNull ImeOptions imeOptions, String[] strArr) {
        int imeAction = imeOptions.getImeAction();
        C21173r.Companion companion = C21173r.INSTANCE;
        int i14 = 3;
        int i15 = 6;
        if (C21173r.m62148m(imeAction, companion.m62152a())) {
            if (!imeOptions.getSingleLine()) {
                i15 = 0;
            }
        } else if (C21173r.m62148m(imeAction, companion.m62156e())) {
            i15 = 1;
        } else if (C21173r.m62148m(imeAction, companion.m62154c())) {
            i15 = 2;
        } else if (C21173r.m62148m(imeAction, companion.m62155d())) {
            i15 = 5;
        } else if (C21173r.m62148m(imeAction, companion.m62157f())) {
            i15 = 7;
        } else if (C21173r.m62148m(imeAction, companion.m62158g())) {
            i15 = 3;
        } else if (C21173r.m62148m(imeAction, companion.m62159h())) {
            i15 = 4;
        } else if (!C21173r.m62148m(imeAction, companion.m62153b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i15;
        imeOptions.m62170g();
        C2498r2.f12846a.m9612a(editorInfo, imeOptions.getHintLocales());
        int keyboardType = imeOptions.getKeyboardType();
        C21187y.Companion companion2 = C21187y.INSTANCE;
        if (C21187y.m62255n(keyboardType, companion2.m62266h())) {
            i14 = 1;
        } else if (C21187y.m62255n(keyboardType, companion2.m62259a())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i14 = 1;
        } else if (C21187y.m62255n(keyboardType, companion2.m62262d())) {
            i14 = 2;
        } else if (!C21187y.m62255n(keyboardType, companion2.m62265g())) {
            if (C21187y.m62255n(keyboardType, companion2.m62268j())) {
                i14 = 17;
            } else if (C21187y.m62255n(keyboardType, companion2.m62261c())) {
                i14 = 33;
            } else if (C21187y.m62255n(keyboardType, companion2.m62264f())) {
                i14 = 129;
            } else if (C21187y.m62255n(keyboardType, companion2.m62263e())) {
                i14 = 18;
            } else {
                if (!C21187y.m62255n(keyboardType, companion2.m62260b())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i14 = 8194;
            }
        }
        editorInfo.inputType = i14;
        if (!imeOptions.getSingleLine() && m9755a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (C21173r.m62148m(imeOptions.getImeAction(), companion.m62152a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (m9755a(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            C21185x.Companion companion3 = C21185x.INSTANCE;
            if (C21185x.m62224i(capitalization, companion3.m62228a())) {
                editorInfo.inputType |= 4096;
            } else if (C21185x.m62224i(capitalization, companion3.m62232e())) {
                editorInfo.inputType |= Segment.SIZE;
            } else if (C21185x.m62224i(capitalization, companion3.m62230c())) {
                editorInfo.inputType |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = C81433t0.m257767n(j14);
        editorInfo.initialSelEnd = C81433t0.m257762i(j14);
        C63605a.m198046e(editorInfo, charSequence);
        if (strArr != null) {
            C63605a.m198044c(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!C2393f.m9032a() || C21187y.m62255n(imeOptions.getKeyboardType(), companion2.m62264f()) || C21187y.m62255n(imeOptions.getKeyboardType(), companion2.m62263e())) {
            C63605a.m198047f(editorInfo, false);
        } else {
            C63605a.m198047f(editorInfo, true);
            C2543u0.f13042a.m9747a(editorInfo);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m9757c(EditorInfo editorInfo, CharSequence charSequence, long j14, ImeOptions imeOptions, String[] strArr, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            strArr = null;
        }
        m9756b(editorInfo, charSequence, j14, imeOptions, strArr);
    }
}
