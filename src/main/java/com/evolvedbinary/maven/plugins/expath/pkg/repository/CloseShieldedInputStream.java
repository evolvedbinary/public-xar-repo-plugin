/*
 * EXPath Package Repository Maven Plugin
 * Copyright (C) 2024, Evolved Binary Ltd
 *
 * admin@evolvedbinary.com
 * https://www.evolvedbinary.com
 *
 * SPDX-License-Identifier: BUSL-1.1
 *
 * Use of this software is governed by the Business Source License 1.1
 * included in the LICENSE file and at www.mariadb.com/bsl11.
 *
 * Change Date: 2029-07-31
 *
 * On the date above, in accordance with the Business Source License, use
 * of this software will be governed by the Apache License, Version 2.0.
 *
 * Additional Use Grant: Production use of the Licensed Work for a permitted
 * purpose. A Permitted Purpose is any purpose other than a Competing Use.
 * A Competing Use means making the Software available to others in a commercial
 * product or service that: substitutes for the Software; substitutes for any
 * other product or service we offer using the Software that exists as of the
 * date we make the Software available; or offers the same or substantially
 * similar functionality as the Software.
 */
package com.evolvedbinary.maven.plugins.expath.pkg.repository;

import java.io.IOException;
import java.io.InputStream;

/**
 * Wrapper around an InputStream that disables the {@link #close()} method.
 */
class CloseShieldedInputStream extends InputStream {

    private final InputStream is;

    CloseShieldedInputStream(final InputStream is) {
        this.is = is;
    }

    @Override
    public int read(final byte b[]) throws IOException {
        return is.read(b);
    }

    @Override
    public int read(final byte b[], final int off, final int len) throws IOException {
        return is.read(b, off, len);
    }

    @Override
    public int read() throws IOException {
        return is.read();
    }

    @Override
    public long skip(final long n) throws IOException {
        return is.skip(n);
    }

    @Override
    public int available() throws IOException {
        return is.available();
    }

    @Override
    public void close() {
        // no-op
    }

    @Override
    public void mark(final int readlimit) {
        is.mark(readlimit);
    }

    @Override
    public void reset() throws IOException {
        is.reset();
    }

    @Override
    public boolean markSupported() {
        return is.markSupported();
    }
}
