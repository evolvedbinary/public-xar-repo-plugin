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
import java.io.OutputStream;

/**
 * Wrapper around an OutputStream that counts the number of bytes written.
 */
class CountingOutputStream extends OutputStream {

    private final OutputStream os;
    private long bytesWritten = 0;

    CountingOutputStream(final OutputStream os) {
        this.os = os;
    }

    @Override
    public void write(final byte[] b) throws IOException {
        os.write(b);
        bytesWritten += b.length;
    }

    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        os.write(b, off, len);
        bytesWritten += len;
    }

    @Override
    public void write(final int b) throws IOException {
        os.write(b);
        bytesWritten++;
    }

    @Override
    public void flush() throws IOException {
        os.flush();
    }

    @Override
    public void close() throws IOException {
        os.close();
    }

    /**
     * Get the number of bytes written to the underlying OutputStream.
     *
     * @return the number of bytes written to the underlying OutputStream.
     */
    public long getBytesWritten() {
        return bytesWritten;
    }
}
