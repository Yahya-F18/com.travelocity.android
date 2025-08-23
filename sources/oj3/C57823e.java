package oj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.Iterator;
import java.util.ServiceLoader;
import nj3.AbstractC55323f0;

/* compiled from: NioPathDeserializer.java */
/* renamed from: oj3.e */
/* loaded from: classes10.dex */
public class C57823e extends AbstractC55323f0<Path> {

    /* renamed from: h */
    public static final boolean f229958h;
    private static final long serialVersionUID = 1;

    static {
        File[] fileArrListRoots = File.listRoots();
        int length = fileArrListRoots.length;
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                break;
            }
            String path = fileArrListRoots[i14].getPath();
            if (path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':') {
                z14 = true;
                break;
            }
            i14++;
        }
        f229958h = z14;
    }

    public C57823e() {
        super((Class<?>) Path.class);
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public Path deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING)) {
            return (Path) abstractC34818g.m103990i0(Path.class, abstractC6657h);
        }
        String strMo4132q0 = abstractC6657h.mo4132q0();
        if (strMo4132q0.indexOf(58) < 0) {
            return Paths.get(strMo4132q0, new String[0]);
        }
        if (f229958h && strMo4132q0.length() >= 2 && Character.isLetter(strMo4132q0.charAt(0)) && strMo4132q0.charAt(1) == ':') {
            return Paths.get(strMo4132q0, new String[0]);
        }
        try {
            URI uri = new URI(strMo4132q0);
            try {
                return Paths.get(uri);
            } catch (FileSystemNotFoundException e14) {
                try {
                    String scheme = uri.getScheme();
                    Iterator it = ServiceLoader.load(FileSystemProvider.class).iterator();
                    while (it.hasNext()) {
                        FileSystemProvider fileSystemProvider = (FileSystemProvider) it.next();
                        if (fileSystemProvider.getScheme().equalsIgnoreCase(scheme)) {
                            return fileSystemProvider.getPath(uri);
                        }
                    }
                    return (Path) abstractC34818g.m103983b0(this.handledType(), strMo4132q0, e14);
                } catch (Throwable th4) {
                    th4.addSuppressed(e14);
                    return (Path) abstractC34818g.m103983b0(this.handledType(), strMo4132q0, th4);
                }
            } catch (Throwable th5) {
                return (Path) abstractC34818g.m103983b0(this.handledType(), strMo4132q0, th5);
            }
        } catch (URISyntaxException e15) {
            return (Path) abstractC34818g.m103983b0(handledType(), strMo4132q0, e15);
        }
    }
}
