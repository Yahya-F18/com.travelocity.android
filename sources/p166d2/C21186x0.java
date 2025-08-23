package p166d2;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.emoji2.text.C3948c;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p166d2.C21185x;
import p166d2.C21187y;
import p562r3.C63605a;
import p724x1.C81433t0;

/* compiled from: TextInputServiceAndroid.android.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "i", "(Landroid/view/inputmethod/EditorInfo;)V", "Ld2/s;", "imeOptions", "Ld2/q0;", "textFieldValue", "h", "(Landroid/view/inputmethod/EditorInfo;Ld2/s;Ld2/q0;)V", "Landroid/view/Choreographer;", "Ljava/util/concurrent/Executor;", "d", "(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;", "", "bits", "flag", "", "g", "(II)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.x0 */
/* loaded from: classes.dex */
public final class C21186x0 {
    @NotNull
    /* renamed from: d */
    public static final Executor m62236d(@NotNull final Choreographer choreographer) {
        return new Executor() { // from class: d2.v0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C21186x0.m62237e(choreographer, runnable);
            }
        };
    }

    /* renamed from: e */
    public static final void m62237e(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: d2.w0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j14) {
                C21186x0.m62238f(runnable, j14);
            }
        });
    }

    /* renamed from: f */
    public static final void m62238f(Runnable runnable, long j14) {
        runnable.run();
    }

    /* renamed from: g */
    public static final boolean m62239g(int i14, int i15) {
        return (i14 & i15) == i15;
    }

    /* renamed from: h */
    public static final void m62240h(@NotNull EditorInfo editorInfo, @NotNull ImeOptions imeOptions, @NotNull TextFieldValue textFieldValue) {
        int imeAction = imeOptions.getImeAction();
        C21173r.Companion companion = C21173r.INSTANCE;
        int i14 = 6;
        if (C21173r.m62148m(imeAction, companion.m62152a())) {
            if (!imeOptions.getSingleLine()) {
                i14 = 0;
            }
        } else if (C21173r.m62148m(imeAction, companion.m62156e())) {
            i14 = 1;
        } else if (C21173r.m62148m(imeAction, companion.m62154c())) {
            i14 = 2;
        } else if (C21173r.m62148m(imeAction, companion.m62155d())) {
            i14 = 5;
        } else if (C21173r.m62148m(imeAction, companion.m62157f())) {
            i14 = 7;
        } else if (C21173r.m62148m(imeAction, companion.m62158g())) {
            i14 = 3;
        } else if (C21173r.m62148m(imeAction, companion.m62159h())) {
            i14 = 4;
        } else if (!C21173r.m62148m(imeAction, companion.m62153b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i14;
        imeOptions.m62170g();
        int keyboardType = imeOptions.getKeyboardType();
        C21187y.Companion companion2 = C21187y.INSTANCE;
        if (C21187y.m62255n(keyboardType, companion2.m62266h())) {
            editorInfo.inputType = 1;
        } else if (C21187y.m62255n(keyboardType, companion2.m62259a())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (C21187y.m62255n(keyboardType, companion2.m62262d())) {
            editorInfo.inputType = 2;
        } else if (C21187y.m62255n(keyboardType, companion2.m62265g())) {
            editorInfo.inputType = 3;
        } else if (C21187y.m62255n(keyboardType, companion2.m62268j())) {
            editorInfo.inputType = 17;
        } else if (C21187y.m62255n(keyboardType, companion2.m62261c())) {
            editorInfo.inputType = 33;
        } else if (C21187y.m62255n(keyboardType, companion2.m62264f())) {
            editorInfo.inputType = 129;
        } else if (C21187y.m62255n(keyboardType, companion2.m62263e())) {
            editorInfo.inputType = 18;
        } else {
            if (!C21187y.m62255n(keyboardType, companion2.m62260b())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!imeOptions.getSingleLine() && m62239g(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (C21173r.m62148m(imeOptions.getImeAction(), companion.m62152a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (m62239g(editorInfo.inputType, 1)) {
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
        editorInfo.initialSelStart = C81433t0.m257767n(textFieldValue.getSelection());
        editorInfo.initialSelEnd = C81433t0.m257762i(textFieldValue.getSelection());
        C63605a.m198046e(editorInfo, textFieldValue.m62133h());
        editorInfo.imeOptions |= 33554432;
    }

    /* renamed from: i */
    public static final void m62241i(EditorInfo editorInfo) {
        if (C3948c.m17958k()) {
            C3948c.m17954c().m17975x(editorInfo);
        }
    }
}
