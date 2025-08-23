package androidx.media3.p022ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.video.VideoDecoderGLSurfaceView;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.p022ui.AspectRatioFrameLayout;
import androidx.media3.p022ui.PlayerControlView;
import java.util.ArrayList;
import java.util.List;
import nm3.AbstractC55507l0;
import p005a3.C0149a;
import p200e5.AbstractC23998b0;
import p200e5.C23995a;
import p200e5.C24006f0;
import p200e5.C24012i0;
import p200e5.InterfaceC24019p;
import p200e5.InterfaceC24027x;
import p261g5.C28881b;

/* loaded from: classes12.dex */
public class PlayerView extends FrameLayout {

    /* renamed from: A */
    public boolean f25313A;

    /* renamed from: B */
    public boolean f25314B;

    /* renamed from: C */
    public int f25315C;

    /* renamed from: d */
    public final ViewOnLayoutChangeListenerC4545b f25316d;

    /* renamed from: e */
    public final AspectRatioFrameLayout f25317e;

    /* renamed from: f */
    public final View f25318f;

    /* renamed from: g */
    public final View f25319g;

    /* renamed from: h */
    public final boolean f25320h;

    /* renamed from: i */
    public final ImageView f25321i;

    /* renamed from: j */
    public final SubtitleView f25322j;

    /* renamed from: k */
    public final View f25323k;

    /* renamed from: l */
    public final TextView f25324l;

    /* renamed from: m */
    public final PlayerControlView f25325m;

    /* renamed from: n */
    public final FrameLayout f25326n;

    /* renamed from: o */
    public final FrameLayout f25327o;

    /* renamed from: p */
    public InterfaceC24027x f25328p;

    /* renamed from: q */
    public boolean f25329q;

    /* renamed from: r */
    public InterfaceC4546c f25330r;

    /* renamed from: s */
    public PlayerControlView.InterfaceC4541m f25331s;

    /* renamed from: t */
    public int f25332t;

    /* renamed from: u */
    public Drawable f25333u;

    /* renamed from: v */
    public int f25334v;

    /* renamed from: w */
    public boolean f25335w;

    /* renamed from: x */
    public CharSequence f25336x;

    /* renamed from: y */
    public int f25337y;

    /* renamed from: z */
    public boolean f25338z;

    /* renamed from: androidx.media3.ui.PlayerView$a */
    public static class C4544a {
        /* renamed from: a */
        public static void m21857a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    /* renamed from: androidx.media3.ui.PlayerView$b */
    public final class ViewOnLayoutChangeListenerC4545b implements InterfaceC24027x.d, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.InterfaceC4541m, PlayerControlView.InterfaceC4532d {

        /* renamed from: d */
        public final AbstractC23998b0.b f25339d = new AbstractC23998b0.b();

        /* renamed from: e */
        public Object f25340e;

        public ViewOnLayoutChangeListenerC4545b() {
        }

        @Override // androidx.media3.p022ui.PlayerControlView.InterfaceC4541m
        /* renamed from: F */
        public void mo21809F(int i14) {
            PlayerView.this.m21844K();
            if (PlayerView.this.f25330r != null) {
                PlayerView.this.f25330r.m21858a(i14);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.m21841H();
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onCues(C28881b c28881b) {
            if (PlayerView.this.f25322j != null) {
                PlayerView.this.f25322j.setCues(c28881b.f107152a);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
            PlayerView.m21832q((TextureView) view, PlayerView.this.f25315C);
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onPlayWhenReadyChanged(boolean z14, int i14) {
            PlayerView.this.m21843J();
            PlayerView.this.m21845L();
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onPlaybackStateChanged(int i14) {
            PlayerView.this.m21843J();
            PlayerView.this.m21846M();
            PlayerView.this.m21845L();
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onPositionDiscontinuity(InterfaceC24027x.e eVar, InterfaceC24027x.e eVar2, int i14) {
            if (PlayerView.this.m21855y() && PlayerView.this.f25313A) {
                PlayerView.this.m21853w();
            }
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onRenderedFirstFrame() {
            if (PlayerView.this.f25318f != null) {
                PlayerView.this.f25318f.setVisibility(4);
            }
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onTracksChanged(C24006f0 c24006f0) {
            InterfaceC24027x interfaceC24027x = (InterfaceC24027x) C4176a.m19074e(PlayerView.this.f25328p);
            AbstractC23998b0 abstractC23998b0Mo20952U = interfaceC24027x.mo70634s(17) ? interfaceC24027x.mo20952U() : AbstractC23998b0.f84258a;
            if (abstractC23998b0Mo20952U.m70501q()) {
                this.f25340e = null;
            } else if (!interfaceC24027x.mo70634s(30) || interfaceC24027x.mo20997p().m70601b()) {
                Object obj = this.f25340e;
                if (obj != null) {
                    int iMo19571b = abstractC23998b0Mo20952U.mo19571b(obj);
                    if (iMo19571b != -1) {
                        if (interfaceC24027x.mo20977h0() == abstractC23998b0Mo20952U.m70497f(iMo19571b, this.f25339d).f84271c) {
                            return;
                        }
                    }
                    this.f25340e = null;
                }
            } else {
                this.f25340e = abstractC23998b0Mo20952U.mo19574g(interfaceC24027x.mo21011z(), this.f25339d, true).f84270b;
            }
            PlayerView.this.m21847N(false);
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onVideoSizeChanged(C24012i0 c24012i0) {
            if (c24012i0.equals(C24012i0.f84496e) || PlayerView.this.f25328p == null || PlayerView.this.f25328p.mo20974g0() == 1) {
                return;
            }
            PlayerView.this.m21842I();
        }

        @Override // androidx.media3.p022ui.PlayerControlView.InterfaceC4532d
        /* renamed from: y */
        public void mo21787y(boolean z14) {
            PlayerView.m21823h(PlayerView.this);
        }
    }

    /* renamed from: androidx.media3.ui.PlayerView$c */
    public interface InterfaceC4546c {
        /* renamed from: a */
        void m21858a(int i14);
    }

    /* renamed from: androidx.media3.ui.PlayerView$d */
    public interface InterfaceC4547d {
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    /* renamed from: D */
    public static void m21815D(AspectRatioFrameLayout aspectRatioFrameLayout, int i14) {
        aspectRatioFrameLayout.setResizeMode(i14);
    }

    /* renamed from: h */
    public static /* synthetic */ InterfaceC4547d m21823h(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    /* renamed from: q */
    public static void m21832q(TextureView textureView, int i14) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i14 != 0) {
            float f14 = width / 2.0f;
            float f15 = height / 2.0f;
            matrix.postRotate(i14, f14, f15);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f14, f15);
        }
        textureView.setTransform(matrix);
    }

    /* renamed from: s */
    public static void m21833s(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(C4197k0.m19237a0(context, resources, C4548R.drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C4548R.color.exo_edit_mode_background_color));
    }

    /* renamed from: t */
    public static void m21834t(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(C4197k0.m19237a0(context, resources, C4548R.drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C4548R.color.exo_edit_mode_background_color, null));
    }

    /* renamed from: A */
    public void m21835A(AspectRatioFrameLayout aspectRatioFrameLayout, float f14) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f14);
        }
    }

    /* renamed from: B */
    public final boolean m21836B(InterfaceC24027x interfaceC24027x) {
        byte[] bArr;
        if (interfaceC24027x.mo70634s(18) && (bArr = interfaceC24027x.mo20990m0().f22907h) != null) {
            return m21837C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
        }
        return false;
    }

    /* renamed from: C */
    public final boolean m21837C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f25332t == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                m21835A(this.f25317e, width);
                this.f25321i.setScaleType(scaleType);
                this.f25321i.setImageDrawable(drawable);
                this.f25321i.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    public final boolean m21838E() {
        InterfaceC24027x interfaceC24027x = this.f25328p;
        if (interfaceC24027x == null) {
            return true;
        }
        int iMo20974g0 = interfaceC24027x.mo20974g0();
        if (!this.f25338z) {
            return false;
        }
        if (this.f25328p.mo70634s(17) && this.f25328p.mo20952U().m70501q()) {
            return false;
        }
        return iMo20974g0 == 1 || iMo20974g0 == 4 || !((InterfaceC24027x) C4176a.m19074e(this.f25328p)).mo21007v();
    }

    /* renamed from: F */
    public void m21839F() {
        m21840G(m21838E());
    }

    /* renamed from: G */
    public final void m21840G(boolean z14) {
        if (m21849P()) {
            this.f25325m.setShowTimeoutMs(z14 ? 0 : this.f25337y);
            this.f25325m.m21767n0();
        }
    }

    /* renamed from: H */
    public final void m21841H() {
        if (!m21849P() || this.f25328p == null) {
            return;
        }
        if (!this.f25325m.m21757c0()) {
            m21856z(true);
        } else if (this.f25314B) {
            this.f25325m.m21754Y();
        }
    }

    /* renamed from: I */
    public final void m21842I() {
        InterfaceC24027x interfaceC24027x = this.f25328p;
        C24012i0 c24012i0Mo20961a0 = interfaceC24027x != null ? interfaceC24027x.mo20961a0() : C24012i0.f84496e;
        int i14 = c24012i0Mo20961a0.f84502a;
        int i15 = c24012i0Mo20961a0.f84503b;
        int i16 = c24012i0Mo20961a0.f84504c;
        float f14 = (i15 == 0 || i14 == 0) ? 0.0f : (i14 * c24012i0Mo20961a0.f84505d) / i15;
        View view = this.f25319g;
        if (view instanceof TextureView) {
            if (f14 > 0.0f && (i16 == 90 || i16 == 270)) {
                f14 = 1.0f / f14;
            }
            if (this.f25315C != 0) {
                view.removeOnLayoutChangeListener(this.f25316d);
            }
            this.f25315C = i16;
            if (i16 != 0) {
                this.f25319g.addOnLayoutChangeListener(this.f25316d);
            }
            m21832q((TextureView) this.f25319g, this.f25315C);
        }
        m21835A(this.f25317e, this.f25320h ? 0.0f : f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m21843J() {
        /*
            r4 = this;
            android.view.View r0 = r4.f25323k
            if (r0 == 0) goto L2b
            e5.x r0 = r4.f25328p
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.mo20974g0()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f25334v
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            e5.x r0 = r4.f25328p
            boolean r0 = r0.mo21007v()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = r1
        L21:
            android.view.View r4 = r4.f25323k
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r4.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.PlayerView.m21843J():void");
    }

    /* renamed from: K */
    public final void m21844K() {
        PlayerControlView playerControlView = this.f25325m;
        if (playerControlView == null || !this.f25329q) {
            setContentDescription(null);
        } else if (playerControlView.m21757c0()) {
            setContentDescription(this.f25314B ? getResources().getString(C4548R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(C4548R.string.exo_controls_show));
        }
    }

    /* renamed from: L */
    public final void m21845L() {
        if (m21855y() && this.f25313A) {
            m21853w();
        } else {
            m21856z(false);
        }
    }

    /* renamed from: M */
    public final void m21846M() {
        TextView textView = this.f25324l;
        if (textView != null) {
            CharSequence charSequence = this.f25336x;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f25324l.setVisibility(0);
            } else {
                InterfaceC24027x interfaceC24027x = this.f25328p;
                if (interfaceC24027x != null) {
                    interfaceC24027x.mo20577a();
                }
                this.f25324l.setVisibility(8);
            }
        }
    }

    /* renamed from: N */
    public final void m21847N(boolean z14) {
        InterfaceC24027x interfaceC24027x = this.f25328p;
        if (interfaceC24027x == null || !interfaceC24027x.mo70634s(30) || interfaceC24027x.mo20997p().m70601b()) {
            if (this.f25335w) {
                return;
            }
            m21852v();
            m21850r();
            return;
        }
        if (z14 && !this.f25335w) {
            m21850r();
        }
        if (interfaceC24027x.mo20997p().m70602c(2)) {
            m21852v();
            return;
        }
        m21850r();
        if (m21848O() && (m21836B(interfaceC24027x) || m21837C(this.f25333u))) {
            return;
        }
        m21852v();
    }

    /* renamed from: O */
    public final boolean m21848O() {
        if (this.f25332t == 0) {
            return false;
        }
        C4176a.m19078i(this.f25321i);
        return true;
    }

    /* renamed from: P */
    public final boolean m21849P() {
        if (!this.f25329q) {
            return false;
        }
        C4176a.m19078i(this.f25325m);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC24027x interfaceC24027x = this.f25328p;
        if (interfaceC24027x != null && interfaceC24027x.mo70634s(16) && this.f25328p.mo20973g()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zM21854x = m21854x(keyEvent.getKeyCode());
        if (zM21854x && m21849P() && !this.f25325m.m21757c0()) {
            m21856z(true);
            return true;
        }
        if (m21851u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m21856z(true);
            return true;
        }
        if (zM21854x && m21849P()) {
            m21856z(true);
        }
        return false;
    }

    public List<C23995a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f25327o;
        if (frameLayout != null) {
            arrayList.add(new C23995a.a(frameLayout, 4).m70495b("Transparent overlay does not impact viewability").m70494a());
        }
        PlayerControlView playerControlView = this.f25325m;
        if (playerControlView != null) {
            arrayList.add(new C23995a.a(playerControlView, 1).m70494a());
        }
        return AbstractC55507l0.m172900u(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C4176a.m19079j(this.f25326n, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f25332t;
    }

    public boolean getControllerAutoShow() {
        return this.f25338z;
    }

    public boolean getControllerHideOnTouch() {
        return this.f25314B;
    }

    public int getControllerShowTimeoutMs() {
        return this.f25337y;
    }

    public Drawable getDefaultArtwork() {
        return this.f25333u;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f25327o;
    }

    public InterfaceC24027x getPlayer() {
        return this.f25328p;
    }

    public int getResizeMode() {
        C4176a.m19078i(this.f25317e);
        return this.f25317e.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f25322j;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f25332t != 0;
    }

    public boolean getUseController() {
        return this.f25329q;
    }

    public View getVideoSurfaceView() {
        return this.f25319g;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m21849P() || this.f25328p == null) {
            return false;
        }
        m21856z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        m21841H();
        return super.performClick();
    }

    /* renamed from: r */
    public final void m21850r() {
        View view = this.f25318f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void setArtworkDisplayMode(int i14) {
        C4176a.m19076g(i14 == 0 || this.f25321i != null);
        if (this.f25332t != i14) {
            this.f25332t = i14;
            m21847N(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.InterfaceC4527b interfaceC4527b) {
        C4176a.m19078i(this.f25317e);
        this.f25317e.setAspectRatioListener(interfaceC4527b);
    }

    public void setControllerAutoShow(boolean z14) {
        this.f25338z = z14;
    }

    public void setControllerHideDuringAds(boolean z14) {
        this.f25313A = z14;
    }

    public void setControllerHideOnTouch(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25314B = z14;
        m21844K();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(PlayerControlView.InterfaceC4532d interfaceC4532d) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setOnFullScreenModeChangedListener(interfaceC4532d);
    }

    public void setControllerShowTimeoutMs(int i14) {
        C4176a.m19078i(this.f25325m);
        this.f25337y = i14;
        if (this.f25325m.m21757c0()) {
            m21839F();
        }
    }

    public void setControllerVisibilityListener(InterfaceC4546c interfaceC4546c) {
        this.f25330r = interfaceC4546c;
        if (interfaceC4546c != null) {
            setControllerVisibilityListener((PlayerControlView.InterfaceC4541m) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C4176a.m19076g(this.f25324l != null);
        this.f25336x = charSequence;
        m21846M();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f25333u != drawable) {
            this.f25333u = drawable;
            m21847N(false);
        }
    }

    public void setErrorMessageProvider(InterfaceC24019p<? super PlaybackException> interfaceC24019p) {
        if (interfaceC24019p != null) {
            m21846M();
        }
    }

    public void setFullscreenButtonClickListener(InterfaceC4547d interfaceC4547d) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setOnFullScreenModeChangedListener(this.f25316d);
    }

    public void setKeepContentOnPlayerReset(boolean z14) {
        if (this.f25335w != z14) {
            this.f25335w = z14;
            m21847N(false);
        }
    }

    public void setPlayer(InterfaceC24027x interfaceC24027x) {
        C4176a.m19076g(Looper.myLooper() == Looper.getMainLooper());
        C4176a.m19070a(interfaceC24027x == null || interfaceC24027x.mo20953V() == Looper.getMainLooper());
        InterfaceC24027x interfaceC24027x2 = this.f25328p;
        if (interfaceC24027x2 == interfaceC24027x) {
            return;
        }
        if (interfaceC24027x2 != null) {
            interfaceC24027x2.mo20995o(this.f25316d);
            if (interfaceC24027x2.mo70634s(27)) {
                View view = this.f25319g;
                if (view instanceof TextureView) {
                    interfaceC24027x2.mo20926A((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    interfaceC24027x2.mo20983j0((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f25322j;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f25328p = interfaceC24027x;
        if (m21849P()) {
            this.f25325m.setPlayer(interfaceC24027x);
        }
        m21843J();
        m21846M();
        m21847N(true);
        if (interfaceC24027x == null) {
            m21853w();
            return;
        }
        if (interfaceC24027x.mo70634s(27)) {
            View view2 = this.f25319g;
            if (view2 instanceof TextureView) {
                interfaceC24027x.mo20956X((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                interfaceC24027x.mo20987l((SurfaceView) view2);
            }
            if (!interfaceC24027x.mo70634s(30) || interfaceC24027x.mo20997p().m70603d(2)) {
                m21842I();
            }
        }
        if (this.f25322j != null && interfaceC24027x.mo70634s(28)) {
            this.f25322j.setCues(interfaceC24027x.mo20948R().f107152a);
        }
        interfaceC24027x.mo20928C(this.f25316d);
        m21856z(false);
    }

    public void setRepeatToggleModes(int i14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setRepeatToggleModes(i14);
    }

    public void setResizeMode(int i14) {
        C4176a.m19078i(this.f25317e);
        this.f25317e.setResizeMode(i14);
    }

    public void setShowBuffering(int i14) {
        if (this.f25334v != i14) {
            this.f25334v = i14;
            m21843J();
        }
    }

    public void setShowFastForwardButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowFastForwardButton(z14);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowMultiWindowTimeBar(z14);
    }

    public void setShowNextButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowNextButton(z14);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowPlayButtonIfPlaybackIsSuppressed(z14);
    }

    public void setShowPreviousButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowPreviousButton(z14);
    }

    public void setShowRewindButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowRewindButton(z14);
    }

    public void setShowShuffleButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowShuffleButton(z14);
    }

    public void setShowSubtitleButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowSubtitleButton(z14);
    }

    public void setShowVrButton(boolean z14) {
        C4176a.m19078i(this.f25325m);
        this.f25325m.setShowVrButton(z14);
    }

    public void setShutterBackgroundColor(int i14) {
        View view = this.f25318f;
        if (view != null) {
            view.setBackgroundColor(i14);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z14) {
        setArtworkDisplayMode(!z14 ? 1 : 0);
    }

    public void setUseController(boolean z14) {
        boolean z15 = true;
        C4176a.m19076g((z14 && this.f25325m == null) ? false : true);
        if (!z14 && !hasOnClickListeners()) {
            z15 = false;
        }
        setClickable(z15);
        if (this.f25329q == z14) {
            return;
        }
        this.f25329q = z14;
        if (m21849P()) {
            this.f25325m.setPlayer(this.f25328p);
        } else {
            PlayerControlView playerControlView = this.f25325m;
            if (playerControlView != null) {
                playerControlView.m21754Y();
                this.f25325m.setPlayer(null);
            }
        }
        m21844K();
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
        View view = this.f25319g;
        if (view instanceof SurfaceView) {
            view.setVisibility(i14);
        }
    }

    /* renamed from: u */
    public boolean m21851u(KeyEvent keyEvent) {
        return m21849P() && this.f25325m.m21751U(keyEvent);
    }

    /* renamed from: v */
    public final void m21852v() {
        ImageView imageView = this.f25321i;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f25321i.setVisibility(4);
        }
    }

    /* renamed from: w */
    public void m21853w() {
        PlayerControlView playerControlView = this.f25325m;
        if (playerControlView != null) {
            playerControlView.m21754Y();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    public final boolean m21854x(int i14) {
        return i14 == 19 || i14 == 270 || i14 == 22 || i14 == 271 || i14 == 20 || i14 == 269 || i14 == 21 || i14 == 268 || i14 == 23;
    }

    /* renamed from: y */
    public final boolean m21855y() {
        InterfaceC24027x interfaceC24027x = this.f25328p;
        return interfaceC24027x != null && interfaceC24027x.mo70634s(16) && this.f25328p.mo20973g() && this.f25328p.mo21007v();
    }

    /* renamed from: z */
    public final void m21856z(boolean z14) {
        if (!(m21855y() && this.f25313A) && m21849P()) {
            boolean z15 = this.f25325m.m21757c0() && this.f25325m.getShowTimeoutMs() <= 0;
            boolean zM21838E = m21838E();
            if (z14 || z15 || zM21838E) {
                m21840G(zM21838E);
            }
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i14) {
        int i15;
        boolean z14;
        boolean z15;
        boolean z16;
        int i16;
        int i17;
        int i18;
        int i19;
        int i24;
        boolean z17;
        int i25;
        boolean z18;
        boolean z19;
        boolean z24;
        int i26;
        super(context, attributeSet, i14);
        ViewOnLayoutChangeListenerC4545b viewOnLayoutChangeListenerC4545b = new ViewOnLayoutChangeListenerC4545b();
        this.f25316d = viewOnLayoutChangeListenerC4545b;
        if (isInEditMode()) {
            this.f25317e = null;
            this.f25318f = null;
            this.f25319g = null;
            this.f25320h = false;
            this.f25321i = null;
            this.f25322j = null;
            this.f25323k = null;
            this.f25324l = null;
            this.f25325m = null;
            this.f25326n = null;
            this.f25327o = null;
            ImageView imageView = new ImageView(context);
            if (C4197k0.f23020a >= 23) {
                m21834t(context, getResources(), imageView);
            } else {
                m21833s(context, getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i27 = C4548R.layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4548R.styleable.PlayerView, i14, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C4548R.styleable.PlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(C4548R.styleable.PlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4548R.styleable.PlayerView_player_layout_id, i27);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerView_use_artwork, true);
                int i28 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.PlayerView_artwork_display_mode, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C4548R.styleable.PlayerView_default_artwork, 0);
                boolean z26 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerView_use_controller, true);
                int i29 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.PlayerView_surface_type, 1);
                int i34 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.PlayerView_resize_mode, 0);
                int i35 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.PlayerView_show_timeout, 5000);
                z15 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerView_hide_on_touch, true);
                boolean z27 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerView_auto_show, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(C4548R.styleable.PlayerView_show_buffering, 0);
                this.f25335w = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerView_keep_content_on_player_reset, this.f25335w);
                boolean z28 = typedArrayObtainStyledAttributes.getBoolean(C4548R.styleable.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                z14 = z27;
                i17 = integer;
                z19 = zHasValue;
                i18 = i34;
                z16 = z28;
                i27 = resourceId;
                i15 = i35;
                i16 = i29;
                z18 = z26;
                i25 = i28;
                i24 = color;
                i19 = resourceId2;
                z17 = z25;
            } catch (Throwable th4) {
                typedArrayObtainStyledAttributes.recycle();
                throw th4;
            }
        } else {
            i15 = 5000;
            z14 = true;
            z15 = true;
            z16 = true;
            i16 = 1;
            i17 = 0;
            i18 = 0;
            i19 = 0;
            i24 = 0;
            z17 = true;
            i25 = 1;
            z18 = true;
            z19 = false;
        }
        LayoutInflater.from(context).inflate(i27, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C4548R.id.exo_content_frame);
        this.f25317e = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m21815D(aspectRatioFrameLayout, i18);
        }
        View viewFindViewById = findViewById(C4548R.id.exo_shutter);
        this.f25318f = viewFindViewById;
        if (viewFindViewById != null && z19) {
            viewFindViewById.setBackgroundColor(i24);
        }
        if (aspectRatioFrameLayout != null && i16 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i16 == 2) {
                this.f25319g = new TextureView(context);
            } else if (i16 == 3) {
                try {
                    int i36 = SphericalGLSurfaceView.f24975p;
                    this.f25319g = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    z24 = true;
                    this.f25319g.setLayoutParams(layoutParams);
                    this.f25319g.setOnClickListener(viewOnLayoutChangeListenerC4545b);
                    this.f25319g.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f25319g, 0);
                } catch (Exception e14) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e14);
                }
            } else if (i16 != 4) {
                SurfaceView surfaceView = new SurfaceView(context);
                if (C4197k0.f23020a >= 34) {
                    C4544a.m21857a(surfaceView);
                }
                this.f25319g = surfaceView;
            } else {
                try {
                    int i37 = VideoDecoderGLSurfaceView.f24853e;
                    this.f25319g = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                } catch (Exception e15) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e15);
                }
            }
            z24 = false;
            this.f25319g.setLayoutParams(layoutParams);
            this.f25319g.setOnClickListener(viewOnLayoutChangeListenerC4545b);
            this.f25319g.setClickable(false);
            aspectRatioFrameLayout.addView(this.f25319g, 0);
        } else {
            this.f25319g = null;
            z24 = false;
        }
        this.f25320h = z24;
        this.f25326n = (FrameLayout) findViewById(C4548R.id.exo_ad_overlay);
        this.f25327o = (FrameLayout) findViewById(C4548R.id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(C4548R.id.exo_artwork);
        this.f25321i = imageView2;
        this.f25332t = (!z17 || i25 == 0 || imageView2 == null) ? 0 : i25;
        if (i19 != 0) {
            this.f25333u = C0149a.getDrawable(getContext(), i19);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4548R.id.exo_subtitles);
        this.f25322j = subtitleView;
        if (subtitleView != null) {
            subtitleView.m21862d();
            subtitleView.m21863e();
        }
        View viewFindViewById2 = findViewById(C4548R.id.exo_buffering);
        this.f25323k = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f25334v = i17;
        TextView textView = (TextView) findViewById(C4548R.id.exo_error_message);
        this.f25324l = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(C4548R.id.exo_controller);
        View viewFindViewById3 = findViewById(C4548R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f25325m = playerControlView;
            i26 = 0;
        } else if (viewFindViewById3 != null) {
            i26 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f25325m = playerControlView2;
            playerControlView2.setId(C4548R.id.exo_controller);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i26 = 0;
            this.f25325m = null;
        }
        PlayerControlView playerControlView3 = this.f25325m;
        this.f25337y = playerControlView3 != null ? i15 : i26;
        this.f25314B = z15;
        this.f25338z = z14;
        this.f25313A = z16;
        this.f25329q = (!z18 || playerControlView3 == null) ? i26 : 1;
        if (playerControlView3 != null) {
            playerControlView3.m21755Z();
            this.f25325m.m21750S(viewOnLayoutChangeListenerC4545b);
        }
        if (z18) {
            setClickable(true);
        }
        m21844K();
    }

    @Deprecated
    public void setControllerVisibilityListener(PlayerControlView.InterfaceC4541m interfaceC4541m) {
        C4176a.m19078i(this.f25325m);
        PlayerControlView.InterfaceC4541m interfaceC4541m2 = this.f25331s;
        if (interfaceC4541m2 == interfaceC4541m) {
            return;
        }
        if (interfaceC4541m2 != null) {
            this.f25325m.m21763j0(interfaceC4541m2);
        }
        this.f25331s = interfaceC4541m;
        if (interfaceC4541m != null) {
            this.f25325m.m21750S(interfaceC4541m);
            setControllerVisibilityListener((InterfaceC4546c) null);
        }
    }
}
