package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.profileinstaller.C4647c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import p598s7.C67999b;
import p598s7.C68000c;
import p598s7.C68006i;
import p598s7.C68007j;

/* compiled from: DeviceProfileWriter.java */
/* renamed from: androidx.profileinstaller.b */
/* loaded from: classes12.dex */
public class C4646b {

    /* renamed from: a */
    @NonNull
    public final AssetManager f25654a;

    /* renamed from: b */
    @NonNull
    public final Executor f25655b;

    /* renamed from: c */
    @NonNull
    public final C4647c.c f25656c;

    /* renamed from: e */
    @NonNull
    public final File f25658e;

    /* renamed from: f */
    @NonNull
    public final String f25659f;

    /* renamed from: g */
    @NonNull
    public final String f25660g;

    /* renamed from: h */
    @NonNull
    public final String f25661h;

    /* renamed from: j */
    public C67999b[] f25663j;

    /* renamed from: k */
    public byte[] f25664k;

    /* renamed from: i */
    public boolean f25662i = false;

    /* renamed from: d */
    public final byte[] f25657d = m22127d();

    public C4646b(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull C4647c.c cVar, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull File file) {
        this.f25654a = assetManager;
        this.f25655b = executor;
        this.f25656c = cVar;
        this.f25659f = str;
        this.f25660g = str2;
        this.f25661h = str3;
        this.f25658e = file;
    }

    /* renamed from: d */
    public static byte[] m22127d() {
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 31) {
            return C68007j.f271957a;
        }
        if (i14 == 29 || i14 == 30) {
            return C68007j.f271958b;
        }
        return null;
    }

    /* renamed from: j */
    public static boolean m22128j() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* renamed from: b */
    public final C4646b m22129b(C67999b[] c67999bArr, byte[] bArr) throws IOException {
        InputStream inputStreamM22133g;
        try {
            inputStreamM22133g = m22133g(this.f25654a, this.f25661h);
        } catch (FileNotFoundException e14) {
            this.f25656c.mo22113a(9, e14);
        } catch (IOException e15) {
            this.f25656c.mo22113a(7, e15);
        } catch (IllegalStateException e16) {
            this.f25663j = null;
            this.f25656c.mo22113a(8, e16);
        }
        if (inputStreamM22133g == null) {
            if (inputStreamM22133g != null) {
                inputStreamM22133g.close();
            }
            return null;
        }
        try {
            this.f25663j = C68006i.m213464r(inputStreamM22133g, C68006i.m213462p(inputStreamM22133g, C68006i.f271956b), bArr, c67999bArr);
            inputStreamM22133g.close();
            return this;
        } catch (Throwable th4) {
            try {
                inputStreamM22133g.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* renamed from: c */
    public final void m22130c() {
        if (!this.f25662i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* renamed from: e */
    public boolean m22131e() {
        if (this.f25657d == null) {
            m22136k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f25658e.exists()) {
            try {
                if (!this.f25658e.createNewFile()) {
                    m22136k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                m22136k(4, null);
                return false;
            }
        } else if (!this.f25658e.canWrite()) {
            m22136k(4, null);
            return false;
        }
        this.f25662i = true;
        return true;
    }

    /* renamed from: f */
    public final InputStream m22132f(AssetManager assetManager) {
        try {
            return m22133g(assetManager, this.f25660g);
        } catch (FileNotFoundException e14) {
            this.f25656c.mo22113a(6, e14);
            return null;
        } catch (IOException e15) {
            this.f25656c.mo22113a(7, e15);
            return null;
        }
    }

    /* renamed from: g */
    public final InputStream m22133g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e14) {
            String message = e14.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f25656c.mo22114b(5, null);
            }
            return null;
        }
    }

    @NonNull
    /* renamed from: h */
    public C4646b m22134h() {
        C4646b c4646bM22129b;
        m22130c();
        if (this.f25657d != null) {
            InputStream inputStreamM22132f = m22132f(this.f25654a);
            if (inputStreamM22132f != null) {
                this.f25663j = m22135i(inputStreamM22132f);
            }
            C67999b[] c67999bArr = this.f25663j;
            if (c67999bArr != null && m22128j() && (c4646bM22129b = m22129b(c67999bArr, this.f25657d)) != null) {
                return c4646bM22129b;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final C67999b[] m22135i(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    C67999b[] c67999bArrM213470x = C68006i.m213470x(inputStream, C68006i.m213462p(inputStream, C68006i.f271955a), this.f25659f);
                    try {
                        inputStream.close();
                        return c67999bArrM213470x;
                    } catch (IOException e14) {
                        this.f25656c.mo22113a(7, e14);
                        return c67999bArrM213470x;
                    }
                } catch (IllegalStateException e15) {
                    this.f25656c.mo22113a(8, e15);
                    return null;
                }
            } catch (IOException e16) {
                this.f25656c.mo22113a(7, e16);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e17) {
                this.f25656c.mo22113a(7, e17);
            }
        }
    }

    /* renamed from: k */
    public final void m22136k(final int i14, final Object obj) {
        this.f25655b.execute(new Runnable() { // from class: s7.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f271929d.f25656c.mo22113a(i14, obj);
            }
        });
    }

    @NonNull
    /* renamed from: l */
    public C4646b m22137l() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        C67999b[] c67999bArr = this.f25663j;
        byte[] bArr = this.f25657d;
        if (c67999bArr != null && bArr != null) {
            m22130c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    C68006i.m213435F(byteArrayOutputStream, bArr);
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (IOException e14) {
                this.f25656c.mo22113a(7, e14);
            } catch (IllegalStateException e15) {
                this.f25656c.mo22113a(8, e15);
            }
            if (!C68006i.m213432C(byteArrayOutputStream, bArr, c67999bArr)) {
                this.f25656c.mo22113a(5, null);
                this.f25663j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f25664k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f25663j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public boolean m22138m() {
        byte[] bArr = this.f25664k;
        if (bArr == null) {
            return false;
        }
        m22130c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f25658e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                C68000c.m213421l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                m22136k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (FileNotFoundException e14) {
                m22136k(6, e14);
                return false;
            } catch (IOException e15) {
                m22136k(7, e15);
                return false;
            }
        } finally {
            this.f25664k = null;
            this.f25663j = null;
        }
    }
}
